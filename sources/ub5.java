// default package

import android.view.TextureView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ub5 implements fj8 {
    public final /* synthetic */ ed5 a;

    public ub5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override // fj8
    public final void J(t87 t87Var) {
        this.a.b.invalidate();
    }

    @Override // fj8
    public final void o(t87 t87Var) {
        ed5 ed5Var = this.a;
        ed5Var.F1.M0(true);
        ed5Var.R3.f.r0(ol.M(13.0f), ol.M(13.0f), 0, 0);
        ed5Var.b.invalidate();
    }

    @Override // fj8
    public final TextureView t() {
        return null;
    }
}
