// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rmb implements kh3 {
    @Override // kh3
    public final void a(nub nubVar, nub nubVar2, int i) {
        qmb qmbVar = new qmb();
        pp6 pp6Var = (pp6) nubVar.f;
        while (pp6Var != null && pp6Var != nubVar2) {
            pp6 pp6Var2 = (pp6) pp6Var.f;
            qmbVar.b(pp6Var);
            pp6Var = pp6Var2;
        }
        qmbVar.g();
        pp6 pp6Var3 = (pp6) nubVar.f;
        qmbVar.f = pp6Var3;
        if (pp6Var3 != null) {
            pp6Var3.e = qmbVar;
        }
        qmbVar.e = nubVar;
        nubVar.f = qmbVar;
        pp6 pp6Var4 = (pp6) nubVar.b;
        qmbVar.b = pp6Var4;
        if (((pp6) qmbVar.f) == null) {
            pp6Var4.d = qmbVar;
        }
    }

    @Override // kh3
    public final char b() {
        return '~';
    }

    @Override // kh3
    public final int c() {
        return 2;
    }

    @Override // kh3
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        return (jh3Var.g < 2 || jh3Var2.g < 2) ? 0 : 2;
    }

    @Override // kh3
    public final char e() {
        return '~';
    }
}
