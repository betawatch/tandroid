// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aq4 extends lh3 {
    @Override // lh3
    public final void D(pp9 pp9Var) {
        View view = pp9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(pp9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new y32(this, pp9Var, animate, view, (byte) 3)).start();
    }

    @Override // lh3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // lh3
    public final long L() {
        return 0L;
    }

    @Override // yo9
    public final long h() {
        return 220L;
    }

    @Override // yo9
    public final long j() {
        return 220L;
    }

    @Override // lh3, g5b
    public final void p(pp9 pp9Var) {
        super.p(pp9Var);
        View view = pp9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
