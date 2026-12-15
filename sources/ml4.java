// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ml4 extends ve3 {
    @Override // ve3
    public final void D(fh9 fh9Var) {
        View view = fh9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(fh9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, fh9Var, animate, view, (byte) 3)).start();
    }

    @Override // ve3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ve3
    public final long L() {
        return 0L;
    }

    @Override // og9
    public final long h() {
        return 220L;
    }

    @Override // og9
    public final long j() {
        return 220L;
    }

    @Override // ve3, uva
    public final void p(fh9 fh9Var) {
        super.p(fh9Var);
        View view = fh9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
