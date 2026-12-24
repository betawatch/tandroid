// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e11 extends iz7 {
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ k11 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e11(k11 k11Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = k11Var;
        this.g0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k11 k11Var = this.h0;
        k11Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        k11Var.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            k11 k11Var = this.h0;
            if (y < k11Var.t0.getBounds().top) {
                k11Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // iz7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        k11 k11Var = this.h0;
        k11Var.p1 = size;
        k11Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(k11Var.p1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
