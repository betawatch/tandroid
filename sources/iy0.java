// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class iy0 extends qn7 {
    public final /* synthetic */ boolean s0;
    public final /* synthetic */ oy0 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy0(oy0 oy0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.t0 = oy0Var;
        this.s0 = z;
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        oy0 oy0Var = this.t0;
        oy0Var.S0(canvas, this);
        super.dispatchDraw(canvas);
        oy0Var.R0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            oy0 oy0Var = this.t0;
            if (y < oy0Var.s0.getBounds().top) {
                oy0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // qn7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        oy0 oy0Var = this.t0;
        oy0Var.q1 = size;
        oy0Var.O0(i, i2);
        if (this.s0) {
            i2 = View.MeasureSpec.makeMeasureSpec(oy0Var.q1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
