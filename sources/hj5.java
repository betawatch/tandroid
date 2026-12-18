// default package

import android.view.TextureView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hj5 implements nt8 {
    public final /* synthetic */ rk5 a;

    public hj5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override // nt8
    public final TextureView N() {
        return null;
    }

    @Override // nt8
    public final void i0(ug7 ug7Var) {
        this.a.b.invalidate();
    }

    @Override // nt8
    public final void l(ug7 ug7Var) {
        rk5 rk5Var = this.a;
        rk5Var.I1.O0(true);
        rk5Var.U3.f.q0(cm.M(13.0f), cm.M(13.0f), 0, 0);
        rk5Var.b.invalidate();
    }
}
