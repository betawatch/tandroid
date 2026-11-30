// default package

import android.view.TextureView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ca5 implements kh8 {
    public final /* synthetic */ lb5 a;

    public ca5(lb5 lb5Var) {
        this.a = lb5Var;
    }

    @Override // kh8
    public final TextureView R() {
        return null;
    }

    @Override // kh8
    public final void b0(a77 a77Var) {
        this.a.b.invalidate();
    }

    @Override // kh8
    public final void n(a77 a77Var) {
        lb5 lb5Var = this.a;
        lb5Var.J1.L0(true);
        lb5Var.V3.f.r0(hl.M(13.0f), hl.M(13.0f), 0, 0);
        lb5Var.b.invalidate();
    }
}
