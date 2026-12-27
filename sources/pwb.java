// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pwb implements wk3 {
    @Override // wk3
    public final void a(fod fodVar, fod fodVar2, int i) {
        owb owbVar = new owb();
        ew6 ew6Var = (ew6) fodVar.f;
        while (ew6Var != null && ew6Var != fodVar2) {
            ew6 ew6Var2 = (ew6) ew6Var.f;
            owbVar.b(ew6Var);
            ew6Var = ew6Var2;
        }
        owbVar.g();
        ew6 ew6Var3 = (ew6) fodVar.f;
        owbVar.f = ew6Var3;
        if (ew6Var3 != null) {
            ew6Var3.e = owbVar;
        }
        owbVar.e = fodVar;
        fodVar.f = owbVar;
        ew6 ew6Var4 = (ew6) fodVar.b;
        owbVar.b = ew6Var4;
        if (((ew6) owbVar.f) == null) {
            ew6Var4.d = owbVar;
        }
    }

    @Override // wk3
    public final char b() {
        return '~';
    }

    @Override // wk3
    public final int c() {
        return 2;
    }

    @Override // wk3
    public final int d(vk3 vk3Var, vk3 vk3Var2) {
        return (vk3Var.g < 2 || vk3Var2.g < 2) ? 0 : 2;
    }

    @Override // wk3
    public final char e() {
        return '~';
    }
}
