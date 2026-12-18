// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e01 extends xx7 {
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ k01 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e01(k01 k01Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = k01Var;
        this.g0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k01 k01Var = this.h0;
        k01Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        k01Var.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            k01 k01Var = this.h0;
            if (y < k01Var.t0.getBounds().top) {
                k01Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // xx7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        k01 k01Var = this.h0;
        k01Var.p1 = size;
        k01Var.I0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(k01Var.p1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
