// default package

import android.view.TextureView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dk5 implements vt8 {
    public final /* synthetic */ nl5 a;

    public dk5(nl5 nl5Var) {
        this.a = nl5Var;
    }

    @Override // vt8
    public final void M(hh7 hh7Var) {
        this.a.b.invalidate();
    }

    @Override // vt8
    public final void k(hh7 hh7Var) {
        nl5 nl5Var = this.a;
        nl5Var.I1.P0(true);
        nl5Var.U3.f.q0(an.M(13.0f), an.M(13.0f), 0, 0);
        nl5Var.b.invalidate();
    }

    @Override // vt8
    public final TextureView z() {
        return null;
    }
}
