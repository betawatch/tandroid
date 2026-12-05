// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gz0 extends rp7 {
    public final /* synthetic */ boolean w0;
    public final /* synthetic */ mz0 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz0(mz0 mz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.x0 = mz0Var;
        this.w0 = z;
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mz0 mz0Var = this.x0;
        mz0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        mz0Var.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            mz0 mz0Var = this.x0;
            if (y < mz0Var.q0.getBounds().top) {
                mz0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // rp7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        mz0 mz0Var = this.x0;
        mz0Var.m1 = size;
        mz0Var.I0(i, i2);
        if (this.w0) {
            i2 = View.MeasureSpec.makeMeasureSpec(mz0Var.m1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
