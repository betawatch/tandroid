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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jdc extends FrameLayout implements oxb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ qdc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdc(qdc qdcVar, Context context) {
        super(context);
        this.d = qdcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(vxb.u0(vxb.b5, qdcVar.H0));
        vxb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qdc qdcVar = this.d;
        float B0 = qdcVar.B0(true);
        float X1 = bm.X1(c4f.a(B0 / bm.O(24.0f), 0.0f, 1.0f), 0, bm.M(12.0f));
        qdcVar.s1.setTranslationY(Math.max(bm.m, B0));
        boolean z = B0 <= ((float) bm.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            bm.q3(qdcVar.getWindow(), bm.B(z ? vxb.u0(vxb.b5, qdcVar.H0) : vxb.s(vxb.u0(vxb.m8, qdcVar.H0), 855638016)) > 0.721f);
        }
        qdcVar.E.setTranslationY(Math.max(qdcVar.E.getHeight() + bm.M(56.0f) + bm.m, B0) + getTranslationY() + ((-r1.getTop()) - qdcVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qdc qdcVar = this.d;
        jwb jwbVar = qdcVar.F1;
        yvb yvbVar = qdcVar.E1;
        if (yvbVar != null && jwbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + yvbVar.w());
            }
            if (yvbVar.w() && jwbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = jwbVar.b(motionEvent);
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
        qdc qdcVar = this.d;
        qdcVar.E.setTranslationY(Math.max(qdcVar.E.getHeight() + bm.M(56.0f) + bm.m, qdcVar.B0(true)) + ((-r0.getTop()) - qdcVar.E.getHeight()) + f);
    }

    @Override // oxb
    public final void updateColors() {
        try {
            this.b.setColor(vxb.u0(vxb.b5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
