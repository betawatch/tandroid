// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gk4 extends zd3 {
    @Override // zd3
    public final void D(pd9 pd9Var) {
        View view = pd9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(pd9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new c22(this, pd9Var, animate, view, (byte) 3)).start();
    }

    @Override // zd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // zd3
    public final long L() {
        return 0L;
    }

    @Override // xc9
    public final long h() {
        return 220L;
    }

    @Override // xc9
    public final long j() {
        return 220L;
    }

    @Override // zd3, sra
    public final void p(pd9 pd9Var) {
        super.p(pd9Var);
        View view = pd9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
