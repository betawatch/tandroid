// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
