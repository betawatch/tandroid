// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ii4 extends ic3 {
    @Override // ic3
    public final void D(na9 na9Var) {
        View view = na9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(na9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new db2(this, na9Var, animate, view)).start();
    }

    @Override // ic3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ic3
    public final long L() {
        return 0L;
    }

    @Override // w99
    public final long h() {
        return 220L;
    }

    @Override // w99
    public final long j() {
        return 220L;
    }

    @Override // ic3, ooa
    public final void p(na9 na9Var) {
        super.p(na9Var);
        View view = na9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
