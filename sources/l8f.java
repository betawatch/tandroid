// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class l8f implements ofa {
    public Object a;

    @Override // ofa
    public final void a(hea heaVar, int i) {
        uj8 uj8Var = new uj8(9);
        uj8Var.b = Integer.valueOf(i);
        rn2 rn2Var = (rn2) this.a;
        uj8Var.c = Boolean.valueOf(((zhd) rn2Var.c).c == 2);
        rn2.L(rn2Var, new etf(uj8Var));
        rn2Var.N();
    }

    @Override // ofa
    public final void b(hea heaVar) {
        me1 me1Var = (me1) heaVar;
        uj8 uj8Var = new uj8(2);
        rn2 rn2Var = (rn2) this.a;
        uj8Var.c = Boolean.valueOf(((zhd) rn2Var.c).c == 2);
        rn2.L(rn2Var, new etf(uj8Var));
        tsf tsfVar = (tsf) rn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a(me1Var);
        me1Var.l = (mhe) rn2Var.f;
    }

    @Override // ofa
    public final void c(hea heaVar, int i) {
        uj8 uj8Var = new uj8(6);
        uj8Var.b = Integer.valueOf(i);
        etf etfVar = new etf(uj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, etfVar);
        tsf tsfVar = (tsf) rn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a((me1) heaVar);
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void d(hea heaVar) {
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void f(hea heaVar, boolean z) {
        etf etfVar = new etf(new uj8(4));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, etfVar);
        tsf tsfVar = (tsf) rn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a((me1) heaVar);
    }

    @Override // ofa
    public final void j(hea heaVar, int i) {
        uj8 uj8Var = new uj8(8);
        uj8Var.b = Integer.valueOf(i);
        etf etfVar = new etf(uj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, etfVar);
        rn2Var.N();
    }

    @Override // ofa
    public final void k(hea heaVar, int i) {
        uj8 uj8Var = new uj8(5);
        uj8Var.b = Integer.valueOf(i);
        etf etfVar = new etf(uj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, etfVar);
        rn2Var.N();
    }

    @Override // ofa
    public final void m(hea heaVar, String str) {
        etf etfVar = new etf(new uj8(7));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, etfVar);
        tsf tsfVar = (tsf) rn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a((me1) heaVar);
        tsf tsfVar2 = (tsf) rn2Var.e;
        u2f.h(tsfVar2);
        String str2 = tsfVar2.k;
        if (str2 == null) {
            tsfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            tsfVar2.b(4);
        }
    }

    @Override // ofa
    public final void o(hea heaVar, String str) {
        etf etfVar = new etf(new uj8(4));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, etfVar);
        tsf tsfVar = (tsf) rn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a((me1) heaVar);
        tsf tsfVar2 = (tsf) rn2Var.e;
        u2f.h(tsfVar2);
        String str2 = tsfVar2.k;
        if (str2 == null) {
            tsfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            tsfVar2.b(4);
        }
    }
}
