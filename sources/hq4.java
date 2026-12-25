// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hq4 extends rh3 {
    @Override // rh3
    public final void D(vo9 vo9Var) {
        View view = vo9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(vo9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new d42(this, vo9Var, animate, view, (byte) 3)).start();
    }

    @Override // rh3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // rh3
    public final long L() {
        return 0L;
    }

    @Override // eo9
    public final long h() {
        return 220L;
    }

    @Override // eo9
    public final long j() {
        return 220L;
    }

    @Override // rh3, o4b
    public final void p(vo9 vo9Var) {
        super.p(vo9Var);
        View view = vo9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
