// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ml4 extends ve3 {
    @Override // ve3
    public final void D(hh9 hh9Var) {
        View view = hh9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(hh9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, hh9Var, animate, view, (byte) 3)).start();
    }

    @Override // ve3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ve3
    public final long L() {
        return 0L;
    }

    @Override // qg9
    public final long h() {
        return 220L;
    }

    @Override // qg9
    public final long j() {
        return 220L;
    }

    @Override // ve3, wva
    public final void p(hh9 hh9Var) {
        super.p(hh9Var);
        View view = hh9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
