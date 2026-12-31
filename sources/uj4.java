// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uj4 extends ad3 {
    @Override // ad3
    public final void D(rc9 rc9Var) {
        View view = rc9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(rc9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new z02(this, rc9Var, animate, view, (byte) 3)).start();
    }

    @Override // ad3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ad3
    public final long L() {
        return 0L;
    }

    @Override // ac9
    public final long h() {
        return 220L;
    }

    @Override // ac9
    public final long j() {
        return 220L;
    }

    @Override // ad3, ipa
    public final void p(rc9 rc9Var) {
        super.p(rc9Var);
        View view = rc9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
