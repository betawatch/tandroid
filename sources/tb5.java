// default package

import android.view.TextureView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tb5 implements ej8 {
    public final /* synthetic */ dd5 a;

    public tb5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override // ej8
    public final void J(s87 s87Var) {
        this.a.b.invalidate();
    }

    @Override // ej8
    public final void o(s87 s87Var) {
        dd5 dd5Var = this.a;
        dd5Var.F1.M0(true);
        dd5Var.R3.f.r0(ol.M(13.0f), ol.M(13.0f), 0, 0);
        dd5Var.b.invalidate();
    }

    @Override // ej8
    public final TextureView t() {
        return null;
    }
}
