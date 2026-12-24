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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ooc extends FrameLayout implements e8c {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ voc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ooc(voc vocVar, Context context) {
        super(context);
        this.d = vocVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(l8c.u0(l8c.b5, vocVar.K0));
        l8c.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        voc vocVar = this.d;
        float C0 = vocVar.C0(true);
        float Y1 = cn.Y1(qhf.a(C0 / cn.O(24.0f), 0.0f, 1.0f), 0, cn.M(12.0f));
        vocVar.v1.setTranslationY(Math.max(cn.m, C0));
        boolean z = C0 <= ((float) cn.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            cn.r3(vocVar.getWindow(), cn.B(z ? l8c.u0(l8c.b5, vocVar.K0) : l8c.s(l8c.u0(l8c.m8, vocVar.K0), 855638016)) > 0.721f);
        }
        vocVar.H.setTranslationY(Math.max(vocVar.H.getHeight() + cn.M(56.0f) + cn.m, C0) + getTranslationY() + ((-r1.getTop()) - vocVar.H.getHeight()));
        this.a.rewind();
        RectF rectF = cn.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        voc vocVar = this.d;
        x6c x6cVar = vocVar.I1;
        m6c m6cVar = vocVar.H1;
        if (m6cVar != null && x6cVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + m6cVar.w());
            }
            if (m6cVar.w() && x6cVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = x6cVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new f10((byte) 16));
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
        voc vocVar = this.d;
        vocVar.H.setTranslationY(Math.max(vocVar.H.getHeight() + cn.M(56.0f) + cn.m, vocVar.C0(true)) + ((-r0.getTop()) - vocVar.H.getHeight()) + f);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.b.setColor(l8c.u0(l8c.b5, this.d.K0));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
