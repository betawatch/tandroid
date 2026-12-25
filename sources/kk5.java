// default package

import android.view.TextureView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kk5 implements zt8 {
    public final /* synthetic */ ul5 a;

    public kk5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override // zt8
    public final TextureView J() {
        return null;
    }

    @Override // zt8
    public final void Y(qh7 qh7Var) {
        this.a.b.invalidate();
    }

    @Override // zt8
    public final void t(qh7 qh7Var) {
        ul5 ul5Var = this.a;
        ul5Var.I1.P0(true);
        ul5Var.U3.f.q0(cn.M(13.0f), cn.M(13.0f), 0, 0);
        ul5Var.b.invalidate();
    }
}
