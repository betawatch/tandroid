// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rk4 extends yd3 {
    @Override // yd3
    public final void D(ue9 ue9Var) {
        View view = ue9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ue9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new b22(this, ue9Var, animate, view, (byte) 3)).start();
    }

    @Override // yd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // yd3
    public final long L() {
        return 0L;
    }

    @Override // de9
    public final long h() {
        return 220L;
    }

    @Override // de9
    public final long j() {
        return 220L;
    }

    @Override // yd3, eta
    public final void p(ue9 ue9Var) {
        super.p(ue9Var);
        View view = ue9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
