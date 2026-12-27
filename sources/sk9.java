// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sk9 extends vg0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ tk9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public sk9(tk9 tk9Var, Context context, int i) {
        super(context);
        this.L = tk9Var;
        this.K = i;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        tk9 tk9Var = this.L;
        rb2 rb2Var = tk9Var.I;
        bj7 bj7Var = tk9.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            rb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            dqb.h(tk9Var.H, canvas, getImageReceiver(), rb2Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
