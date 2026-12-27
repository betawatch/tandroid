// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sj9 extends vg0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ tj9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public sj9(tj9 tj9Var, Context context, int i) {
        super(context);
        this.L = tj9Var;
        this.K = i;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        tj9 tj9Var = this.L;
        qb2 qb2Var = tj9Var.I;
        ni7 ni7Var = tj9.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            qb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            epb.h(tj9Var.H, canvas, getImageReceiver(), qb2Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
