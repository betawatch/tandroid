// default package

import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nca implements u45, t45 {
    public final /* synthetic */ oca a;

    public /* synthetic */ nca(oca ocaVar) {
        this.a = ocaVar;
    }

    @Override // u45
    public final int i() {
        return p0c.u0(p0c.X5, this.a.H0);
    }

    @Override // t45
    public final void o(int i) {
        oca ocaVar = this.a;
        wt3 wt3Var = ocaVar.c2;
        if (Build.VERSION.SDK_INT < 31 || wt3Var == null) {
            return;
        }
        if (q7e.a(i, 4)) {
            wt3Var.h(ocaVar.V0.e());
        }
        wt3Var.e(ocaVar.e2, ocaVar.b.getWidth(), ocaVar.b.getHeight());
    }
}
