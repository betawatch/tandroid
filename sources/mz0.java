// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mz0 extends ws7 {
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ sz0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz0(sz0 sz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.e0 = sz0Var;
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sz0 sz0Var = this.e0;
        sz0Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        sz0Var.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            sz0 sz0Var = this.e0;
            if (y < sz0Var.q0.getBounds().top) {
                sz0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // ws7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        sz0 sz0Var = this.e0;
        sz0Var.m1 = size;
        sz0Var.J0(i, i2);
        if (this.d0) {
            i2 = View.MeasureSpec.makeMeasureSpec(sz0Var.m1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
