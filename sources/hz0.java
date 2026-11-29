// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hz0 extends jn7 {
    public final /* synthetic */ boolean s0;
    public final /* synthetic */ nz0 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz0(nz0 nz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.t0 = nz0Var;
        this.s0 = z;
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nz0 nz0Var = this.t0;
        nz0Var.S0(canvas, this);
        super.dispatchDraw(canvas);
        nz0Var.R0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            nz0 nz0Var = this.t0;
            if (y < nz0Var.s0.getBounds().top) {
                nz0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // jn7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        nz0 nz0Var = this.t0;
        nz0Var.q1 = size;
        nz0Var.O0(i, i2);
        if (this.s0) {
            i2 = View.MeasureSpec.makeMeasureSpec(nz0Var.q1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
