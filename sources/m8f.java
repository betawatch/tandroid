// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class m8f implements pfa {
    public Object a;

    @Override // pfa
    public final void a(iea ieaVar, int i) {
        vj8 vj8Var = new vj8(9);
        vj8Var.b = Integer.valueOf(i);
        rn2 rn2Var = (rn2) this.a;
        vj8Var.c = Boolean.valueOf(((aid) rn2Var.c).c == 2);
        rn2.L(rn2Var, new ftf(vj8Var));
        rn2Var.N();
    }

    @Override // pfa
    public final void b(iea ieaVar) {
        me1 me1Var = (me1) ieaVar;
        vj8 vj8Var = new vj8(2);
        rn2 rn2Var = (rn2) this.a;
        vj8Var.c = Boolean.valueOf(((aid) rn2Var.c).c == 2);
        rn2.L(rn2Var, new ftf(vj8Var));
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a(me1Var);
        me1Var.l = (nhe) rn2Var.f;
    }

    @Override // pfa
    public final void c(iea ieaVar, int i) {
        vj8 vj8Var = new vj8(6);
        vj8Var.b = Integer.valueOf(i);
        ftf ftfVar = new ftf(vj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a((me1) ieaVar);
    }

    @Override // pfa
    public final /* bridge */ /* synthetic */ void d(iea ieaVar) {
    }

    @Override // pfa
    public final /* bridge */ /* synthetic */ void f(iea ieaVar, boolean z) {
        ftf ftfVar = new ftf(new vj8(4));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a((me1) ieaVar);
    }

    @Override // pfa
    public final void j(iea ieaVar, int i) {
        vj8 vj8Var = new vj8(8);
        vj8Var.b = Integer.valueOf(i);
        ftf ftfVar = new ftf(vj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        rn2Var.N();
    }

    @Override // pfa
    public final void k(iea ieaVar, int i) {
        vj8 vj8Var = new vj8(5);
        vj8Var.b = Integer.valueOf(i);
        ftf ftfVar = new ftf(vj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        rn2Var.N();
    }

    @Override // pfa
    public final void m(iea ieaVar, String str) {
        ftf ftfVar = new ftf(new vj8(7));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a((me1) ieaVar);
        usf usfVar2 = (usf) rn2Var.e;
        v2f.h(usfVar2);
        String str2 = usfVar2.k;
        if (str2 == null) {
            usfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            usfVar2.b(4);
        }
    }

    @Override // pfa
    public final void o(iea ieaVar, String str) {
        ftf ftfVar = new ftf(new vj8(4));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a((me1) ieaVar);
        usf usfVar2 = (usf) rn2Var.e;
        v2f.h(usfVar2);
        String str2 = usfVar2.k;
        if (str2 == null) {
            usfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            usfVar2.b(4);
        }
    }
}
