// default package

import android.view.TextureView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class le5 implements um8 {
    public final /* synthetic */ uf5 a;

    public le5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override // um8
    public final void h(ab7 ab7Var) {
        uf5 uf5Var = this.a;
        uf5Var.F1.O0(true);
        uf5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        uf5Var.b.invalidate();
    }

    @Override // um8
    public final TextureView m0() {
        return null;
    }

    @Override // um8
    public final void w0(ab7 ab7Var) {
        this.a.b.invalidate();
    }
}
