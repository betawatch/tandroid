// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lz0 extends xp7 {
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ rz0 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz0(rz0 rz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.d0 = rz0Var;
        this.c0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rz0 rz0Var = this.d0;
        rz0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        rz0Var.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            rz0 rz0Var = this.d0;
            if (y < rz0Var.q0.getBounds().top) {
                rz0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // xp7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        rz0 rz0Var = this.d0;
        rz0Var.m1 = size;
        rz0Var.I0(i, i2);
        if (this.c0) {
            i2 = View.MeasureSpec.makeMeasureSpec(rz0Var.m1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
