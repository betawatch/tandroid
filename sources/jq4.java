// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jq4 extends th3 {
    @Override // th3
    public final void D(vp9 vp9Var) {
        View view = vp9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(vp9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new f42(this, vp9Var, animate, view, (byte) 3)).start();
    }

    @Override // th3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // th3
    public final long L() {
        return 0L;
    }

    @Override // ep9
    public final long h() {
        return 220L;
    }

    @Override // ep9
    public final long j() {
        return 220L;
    }

    @Override // th3, n5b
    public final void p(vp9 vp9Var) {
        super.p(vp9Var);
        View view = vp9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
