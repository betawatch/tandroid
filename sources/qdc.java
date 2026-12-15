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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qdc extends FrameLayout implements vxb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ xdc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qdc(xdc xdcVar, Context context) {
        super(context);
        this.d = xdcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(cyb.u0(cyb.b5, xdcVar.H0));
        cyb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xdc xdcVar = this.d;
        float B0 = xdcVar.B0(true);
        float X1 = bm.X1(m4f.a(B0 / bm.O(24.0f), 0.0f, 1.0f), 0, bm.M(12.0f));
        xdcVar.s1.setTranslationY(Math.max(bm.m, B0));
        boolean z = B0 <= ((float) bm.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            bm.q3(xdcVar.getWindow(), bm.B(z ? cyb.u0(cyb.b5, xdcVar.H0) : cyb.s(cyb.u0(cyb.m8, xdcVar.H0), 855638016)) > 0.721f);
        }
        xdcVar.E.setTranslationY(Math.max(xdcVar.E.getHeight() + bm.M(56.0f) + bm.m, B0) + getTranslationY() + ((-r1.getTop()) - xdcVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xdc xdcVar = this.d;
        qwb qwbVar = xdcVar.F1;
        fwb fwbVar = xdcVar.E1;
        if (fwbVar != null && qwbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + fwbVar.w());
            }
            if (fwbVar.w() && qwbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = qwbVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new zz((byte) 17));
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
        xdc xdcVar = this.d;
        xdcVar.E.setTranslationY(Math.max(xdcVar.E.getHeight() + bm.M(56.0f) + bm.m, xdcVar.B0(true)) + ((-r0.getTop()) - xdcVar.E.getHeight()) + f);
    }

    @Override // vxb
    public final void updateColors() {
        try {
            this.b.setColor(cyb.u0(cyb.b5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
