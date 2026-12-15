// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri5 implements qu4, vd, yz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej5 b;

    public /* synthetic */ ri5(ej5 ej5Var, byte b) {
        this.a = b;
        this.b = ej5Var;
    }

    @Override // qu4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        ej5 ej5Var = this.b;
        switch (b) {
            case 1:
                ej5Var.t0();
                break;
            default:
                ej5Var.finishFragment();
                break;
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        int i = bm.I0(rddVar, false).d;
        ej5 ej5Var = this.b;
        ej5Var.n0 = i;
        p91 p91Var = ej5Var.G;
        if (p91Var != null) {
            p91Var.setPadding(0, 0, 0, i);
        }
        ej5Var.m0();
        ej5Var.k0();
        return rdd.b;
    }
}
