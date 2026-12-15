// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ll4 extends ve3 {
    @Override // ve3
    public final void D(eh9 eh9Var) {
        View view = eh9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(eh9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, eh9Var, animate, view, (byte) 3)).start();
    }

    @Override // ve3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ve3
    public final long L() {
        return 0L;
    }

    @Override // ng9
    public final long h() {
        return 220L;
    }

    @Override // ng9
    public final long j() {
        return 220L;
    }

    @Override // ve3, tva
    public final void p(eh9 eh9Var) {
        super.p(eh9Var);
        View view = eh9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
