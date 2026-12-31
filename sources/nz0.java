// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nz0 extends yo7 {
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ sz0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz0(sz0 sz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = sz0Var;
        this.g0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sz0 sz0Var = this.h0;
        sz0Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        sz0Var.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            sz0 sz0Var = this.h0;
            if (y < sz0Var.t0.getBounds().top) {
                sz0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // yo7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        sz0 sz0Var = this.h0;
        sz0Var.p1 = size;
        sz0Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(sz0Var.p1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
