// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iz0 extends km7 {
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ nz0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz0(nz0 nz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = nz0Var;
        this.g0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nz0 nz0Var = this.h0;
        nz0Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        nz0Var.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            nz0 nz0Var = this.h0;
            if (y < nz0Var.t0.getBounds().top) {
                nz0Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // km7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        nz0 nz0Var = this.h0;
        nz0Var.p1 = size;
        nz0Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(nz0Var.p1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
