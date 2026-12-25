// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d11 extends uy7 {
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ j11 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d11(j11 j11Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = j11Var;
        this.g0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        j11 j11Var = this.h0;
        j11Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        j11Var.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            j11 j11Var = this.h0;
            if (y < j11Var.t0.getBounds().top) {
                j11Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // uy7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        j11 j11Var = this.h0;
        j11Var.p1 = size;
        j11Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(j11Var.p1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
