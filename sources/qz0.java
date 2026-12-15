// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qz0 extends or7 {
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ wz0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz0(wz0 wz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.e0 = wz0Var;
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wz0 wz0Var = this.e0;
        wz0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        wz0Var.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            wz0 wz0Var = this.e0;
            if (y < wz0Var.q0.getBounds().top) {
                wz0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // or7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        wz0 wz0Var = this.e0;
        wz0Var.m1 = size;
        wz0Var.I0(i, i2);
        if (this.d0) {
            i2 = View.MeasureSpec.makeMeasureSpec(wz0Var.m1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
