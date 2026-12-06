// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tk4 extends ee3 {
    @Override // ee3
    public final void D(ef9 ef9Var) {
        View view = ef9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ef9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, ef9Var, animate, view, (byte) 3)).start();
    }

    @Override // ee3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ee3
    public final long L() {
        return 0L;
    }

    @Override // ne9
    public final long h() {
        return 220L;
    }

    @Override // ne9
    public final long j() {
        return 220L;
    }

    @Override // ee3, rta
    public final void p(ef9 ef9Var) {
        super.p(ef9Var);
        View view = ef9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
