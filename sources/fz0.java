// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fz0 extends gp7 {
    public final /* synthetic */ boolean w0;
    public final /* synthetic */ lz0 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz0(lz0 lz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.x0 = lz0Var;
        this.w0 = z;
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lz0 lz0Var = this.x0;
        lz0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        lz0Var.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            lz0 lz0Var = this.x0;
            if (y < lz0Var.q0.getBounds().top) {
                lz0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // gp7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        lz0 lz0Var = this.x0;
        lz0Var.m1 = size;
        lz0Var.I0(i, i2);
        if (this.w0) {
            i2 = View.MeasureSpec.makeMeasureSpec(lz0Var.m1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
