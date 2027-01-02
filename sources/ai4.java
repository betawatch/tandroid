// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ai4 extends wb3 {
    @Override // wb3
    public final void D(z89 z89Var) {
        View view = z89Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(z89Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new m02(this, z89Var, animate, view, (byte) 3)).start();
    }

    @Override // wb3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // wb3
    public final long L() {
        return 0L;
    }

    @Override // i89
    public final long h() {
        return 220L;
    }

    @Override // i89
    public final long j() {
        return 220L;
    }

    @Override // wb3, lka
    public final void p(z89 z89Var) {
        super.p(z89Var);
        View view = z89Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
