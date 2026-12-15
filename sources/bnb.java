// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bnb implements kh3 {
    @Override // kh3
    public final void a(wub wubVar, wub wubVar2, int i) {
        anb anbVar = new anb();
        sp6 sp6Var = (sp6) wubVar.f;
        while (sp6Var != null && sp6Var != wubVar2) {
            sp6 sp6Var2 = (sp6) sp6Var.f;
            anbVar.b(sp6Var);
            sp6Var = sp6Var2;
        }
        anbVar.g();
        sp6 sp6Var3 = (sp6) wubVar.f;
        anbVar.f = sp6Var3;
        if (sp6Var3 != null) {
            sp6Var3.e = anbVar;
        }
        anbVar.e = wubVar;
        wubVar.f = anbVar;
        sp6 sp6Var4 = (sp6) wubVar.b;
        anbVar.b = sp6Var4;
        if (((sp6) anbVar.f) == null) {
            sp6Var4.d = anbVar;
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
