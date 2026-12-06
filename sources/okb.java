// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class okb implements ug3 {
    @Override // ug3
    public final void a(isb isbVar, isb isbVar2, int i) {
        nkb nkbVar = new nkb();
        pn6 pn6Var = (pn6) isbVar.f;
        while (pn6Var != null && pn6Var != isbVar2) {
            pn6 pn6Var2 = (pn6) pn6Var.f;
            nkbVar.b(pn6Var);
            pn6Var = pn6Var2;
        }
        nkbVar.g();
        pn6 pn6Var3 = (pn6) isbVar.f;
        nkbVar.f = pn6Var3;
        if (pn6Var3 != null) {
            pn6Var3.e = nkbVar;
        }
        nkbVar.e = isbVar;
        isbVar.f = nkbVar;
        pn6 pn6Var4 = (pn6) isbVar.b;
        nkbVar.b = pn6Var4;
        if (((pn6) nkbVar.f) == null) {
            pn6Var4.d = nkbVar;
        }
    }

    @Override // ug3
    public final char b() {
        return '~';
    }

    @Override // ug3
    public final int c() {
        return 2;
    }

    @Override // ug3
    public final int d(tg3 tg3Var, tg3 tg3Var2) {
        return (tg3Var.g < 2 || tg3Var2.g < 2) ? 0 : 2;
    }

    @Override // ug3
    public final char e() {
        return '~';
    }
}
