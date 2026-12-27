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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t7e extends FrameLayout implements hrd {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ a8e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7e(a8e a8eVar, Context context) {
        super(context);
        this.d = a8eVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(ord.u0(ord.b5, a8eVar.K0));
        ord.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a8e a8eVar = this.d;
        float C0 = a8eVar.C0(true);
        float Y1 = an.Y1(x0h.a(C0 / an.O(24.0f), 0.0f, 1.0f), 0, an.M(12.0f));
        a8eVar.v1.setTranslationY(Math.max(an.m, C0));
        boolean z = C0 <= ((float) an.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            an.s3(a8eVar.getWindow(), an.B(z ? ord.u0(ord.b5, a8eVar.K0) : ord.s(ord.u0(ord.m8, a8eVar.K0), 855638016)) > 0.721f);
        }
        a8eVar.H.setTranslationY(Math.max(a8eVar.H.getHeight() + an.M(56.0f) + an.m, C0) + getTranslationY() + ((-r1.getTop()) - a8eVar.H.getHeight()));
        this.a.rewind();
        RectF rectF = an.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a8e a8eVar = this.d;
        bqd bqdVar = a8eVar.I1;
        qpd qpdVar = a8eVar.H1;
        if (qpdVar != null && bqdVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + qpdVar.w());
            }
            if (qpdVar.w() && bqdVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = bqdVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new d10((byte) 16));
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
        a8e a8eVar = this.d;
        a8eVar.H.setTranslationY(Math.max(a8eVar.H.getHeight() + an.M(56.0f) + an.m, a8eVar.C0(true)) + ((-r0.getTop()) - a8eVar.H.getHeight()) + f);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.b.setColor(ord.u0(ord.b5, this.d.K0));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
