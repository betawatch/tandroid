// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class il4 extends qe3 {
    @Override // qe3
    public final void D(cj9 cj9Var) {
        View view = cj9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(cj9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new z12(this, cj9Var, animate, view, (byte) 3)).start();
    }

    @Override // qe3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // qe3
    public final long L() {
        return 0L;
    }

    @Override // li9
    public final long h() {
        return 220L;
    }

    @Override // li9
    public final long j() {
        return 220L;
    }

    @Override // qe3, vxa
    public final void p(cj9 cj9Var) {
        super.p(cj9Var);
        View view = cj9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
