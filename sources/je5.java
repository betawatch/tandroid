// default package

import android.view.TextureView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class je5 implements rm8 {
    public final /* synthetic */ sf5 a;

    public je5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override // rm8
    public final void h(xa7 xa7Var) {
        sf5 sf5Var = this.a;
        sf5Var.F1.O0(true);
        sf5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        sf5Var.b.invalidate();
    }

    @Override // rm8
    public final TextureView m0() {
        return null;
    }

    @Override // rm8
    public final void w0(xa7 xa7Var) {
        this.a.b.invalidate();
    }
}
