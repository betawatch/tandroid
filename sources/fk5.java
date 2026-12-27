// default package

import android.view.TextureView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fk5 implements vu8 {
    public final /* synthetic */ pl5 a;

    public fk5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override // vu8
    public final void M(vh7 vh7Var) {
        this.a.b.invalidate();
    }

    @Override // vu8
    public final void k(vh7 vh7Var) {
        pl5 pl5Var = this.a;
        pl5Var.I1.P0(true);
        pl5Var.U3.f.q0(an.M(13.0f), an.M(13.0f), 0, 0);
        pl5Var.b.invalidate();
    }

    @Override // vu8
    public final TextureView z() {
        return null;
    }
}
