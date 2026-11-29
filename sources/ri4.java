// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ri4 extends hd3 {
    @Override // hd3
    public final void D(xa9 xa9Var) {
        View view = xa9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(xa9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new ac2(this, xa9Var, animate, view)).start();
    }

    @Override // hd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // hd3
    public final long L() {
        return 0L;
    }

    @Override // fa9
    public final long h() {
        return 220L;
    }

    @Override // fa9
    public final long j() {
        return 220L;
    }

    @Override // hd3, woa
    public final void p(xa9 xa9Var) {
        super.p(xa9Var);
        View view = xa9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
