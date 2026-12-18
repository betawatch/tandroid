// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dp4 extends pg3 {
    @Override // pg3
    public final void D(co9 co9Var) {
        View view = co9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(co9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new i32(this, co9Var, animate, view, (byte) 3)).start();
    }

    @Override // pg3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // pg3
    public final long L() {
        return 0L;
    }

    @Override // ln9
    public final long h() {
        return 220L;
    }

    @Override // ln9
    public final long j() {
        return 220L;
    }

    @Override // pg3, r3b
    public final void p(co9 co9Var) {
        super.p(co9Var);
        View view = co9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
