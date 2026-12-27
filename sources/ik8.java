// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ik8 extends oo9 {
    public final /* synthetic */ boolean i3;
    public final /* synthetic */ rk8 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ik8(rk8 rk8Var, Context context, krd krdVar, int i) {
        super(context, krdVar);
        this.j3 = rk8Var;
        this.i3 = i;
    }

    @Override // oo9
    public final Integer d1(int i) {
        rk8 rk8Var = this.j3;
        if ((i < rk8Var.f0 || i >= rk8Var.g0) && (i < rk8Var.h0 || i >= rk8Var.i0)) {
            return super.d1(i);
        }
        return 0;
    }

    @Override // oo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        rk8 rk8Var = this.j3;
        xk8 xk8Var = rk8Var.I;
        if (!rk8Var.K || xk8Var == null || rk8Var.J == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(xk8Var.getLeft() + rk8Var.J.getLeft(), rk8Var.J.getTop());
        xk8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        rk8 rk8Var = this.j3;
        rk8Var.h();
        if (rk8Var.O != null) {
            if (rk8Var.N == null || !rk8Var.b()) {
                return;
            }
            rk8Var.N.q(false);
            return;
        }
        yk8 yk8Var = rk8Var.t0;
        jgb jgbVar = this.i3 ? yk8Var.c : yk8Var.b;
        if (jgbVar == null || !rk8Var.b()) {
            return;
        }
        jgbVar.a();
    }
}
