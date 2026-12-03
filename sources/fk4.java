// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fk4 extends yd3 {
    @Override // yd3
    public final void D(od9 od9Var) {
        View view = od9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(od9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new b22(this, od9Var, animate, view, (byte) 3)).start();
    }

    @Override // yd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // yd3
    public final long L() {
        return 0L;
    }

    @Override // wc9
    public final long h() {
        return 220L;
    }

    @Override // wc9
    public final long j() {
        return 220L;
    }

    @Override // yd3, rra
    public final void p(od9 od9Var) {
        super.p(od9Var);
        View view = od9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
