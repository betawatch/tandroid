// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jl4 extends ve3 {
    @Override // ve3
    public final void D(bh9 bh9Var) {
        View view = bh9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(bh9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, bh9Var, animate, view, (byte) 3)).start();
    }

    @Override // ve3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ve3
    public final long L() {
        return 0L;
    }

    @Override // kg9
    public final long h() {
        return 220L;
    }

    @Override // kg9
    public final long j() {
        return 220L;
    }

    @Override // ve3, qva
    public final void p(bh9 bh9Var) {
        super.p(bh9Var);
        View view = bh9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
