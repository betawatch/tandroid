// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class pi4 extends lc3 {
    @Override // lc3
    public final void D(ub9 ub9Var) {
        View view = ub9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ub9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new eb2(this, ub9Var, animate, view)).start();
    }

    @Override // lc3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // lc3
    public final long L() {
        return 0L;
    }

    @Override // cb9
    public final long h() {
        return 220L;
    }

    @Override // cb9
    public final long j() {
        return 220L;
    }

    @Override // lc3, vpa
    public final void p(ub9 ub9Var) {
        super.p(ub9Var);
        View view = ub9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
