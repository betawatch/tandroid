// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jgc extends FrameLayout implements h0c {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ qgc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgc(qgc qgcVar, Context context) {
        super(context);
        this.d = qgcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(p0c.u0(p0c.b5, qgcVar.H0));
        p0c.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qgc qgcVar = this.d;
        float C0 = qgcVar.C0(true);
        float Y1 = bm.Y1(u7f.a(C0 / bm.O(24.0f), 0.0f, 1.0f), 0, bm.M(12.0f));
        qgcVar.s1.setTranslationY(Math.max(bm.m, C0));
        boolean z = C0 <= ((float) bm.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            bm.r3(qgcVar.getWindow(), bm.B(z ? p0c.u0(p0c.b5, qgcVar.H0) : p0c.s(p0c.u0(p0c.m8, qgcVar.H0), 855638016)) > 0.721f);
        }
        qgcVar.E.setTranslationY(Math.max(qgcVar.E.getHeight() + bm.M(56.0f) + bm.m, C0) + getTranslationY() + ((-r1.getTop()) - qgcVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qgc qgcVar = this.d;
        bzb bzbVar = qgcVar.F1;
        qyb qybVar = qgcVar.E1;
        if (qybVar != null && bzbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + qybVar.w());
            }
            if (qybVar.w() && bzbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = bzbVar.b(motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("TA2", "checkOnTap=" + b);
            }
            if (b) {
                motionEvent.setAction(3);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new a00((byte) 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        qgc qgcVar = this.d;
        qgcVar.E.setTranslationY(Math.max(qgcVar.E.getHeight() + bm.M(56.0f) + bm.m, qgcVar.C0(true)) + ((-r0.getTop()) - qgcVar.E.getHeight()) + f);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.b.setColor(p0c.u0(p0c.b5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
