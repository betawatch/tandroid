// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj5 implements pu4, vd, l18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj5 b;

    public /* synthetic */ cj5(pj5 pj5Var, byte b) {
        this.a = b;
        this.b = pj5Var;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        int i = bm.J0(bhdVar, false).d;
        pj5 pj5Var = this.b;
        pj5Var.n0 = i;
        m91 m91Var = pj5Var.G;
        if (m91Var != null) {
            m91Var.setPadding(0, 0, 0, i);
        }
        pj5Var.l0();
        pj5Var.j0();
        return bhd.b;
    }

    @Override // pu4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        pj5 pj5Var = this.b;
        switch (b) {
            case 1:
                pj5Var.t0();
                break;
            default:
                pj5Var.finishFragment();
                break;
        }
    }
}
