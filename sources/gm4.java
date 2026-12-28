// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gm4 extends qe3 {
    @Override // qe3
    public final void D(kg9 kg9Var) {
        View view = kg9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(kg9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new c22(this, kg9Var, animate, view, (byte) 3)).start();
    }

    @Override // qe3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // qe3
    public final long L() {
        return 0L;
    }

    @Override // tf9
    public final long h() {
        return 220L;
    }

    @Override // tf9
    public final long j() {
        return 220L;
    }

    @Override // qe3, fua
    public final void p(kg9 kg9Var) {
        super.p(kg9Var);
        View view = kg9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
