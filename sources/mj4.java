// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mj4 extends fd3 {
    @Override // fd3
    public final void D(zc9 zc9Var) {
        View view = zc9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(zc9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new o12(this, zc9Var, animate, view, (byte) 3)).start();
    }

    @Override // fd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // fd3
    public final long L() {
        return 0L;
    }

    @Override // hc9
    public final long h() {
        return 220L;
    }

    @Override // hc9
    public final long j() {
        return 220L;
    }

    @Override // fd3, cra
    public final void p(zc9 zc9Var) {
        super.p(zc9Var);
        View view = zc9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
