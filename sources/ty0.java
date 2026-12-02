// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ty0 extends qo7 {
    public final /* synthetic */ boolean s0;
    public final /* synthetic */ zy0 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty0(zy0 zy0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.t0 = zy0Var;
        this.s0 = z;
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zy0 zy0Var = this.t0;
        zy0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        zy0Var.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            zy0 zy0Var = this.t0;
            if (y < zy0Var.q0.getBounds().top) {
                zy0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // qo7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        zy0 zy0Var = this.t0;
        zy0Var.m1 = size;
        zy0Var.I0(i, i2);
        if (this.s0) {
            i2 = View.MeasureSpec.makeMeasureSpec(zy0Var.m1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
