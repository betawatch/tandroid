// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gk4 extends yd3 {
    @Override // yd3
    public final void D(pd9 pd9Var) {
        View view = pd9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(pd9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new b22(this, pd9Var, animate, view, (byte) 3)).start();
    }

    @Override // yd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // yd3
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

    @Override // yd3, sra
    public final void p(pd9 pd9Var) {
        super.p(pd9Var);
        View view = pd9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
