// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ugb implements bf3 {
    @Override // bf3
    public final void a(nob nobVar, nob nobVar2, int i) {
        tgb tgbVar = new tgb();
        hl6 hl6Var = (hl6) nobVar.f;
        while (hl6Var != null && hl6Var != nobVar2) {
            hl6 hl6Var2 = (hl6) hl6Var.f;
            tgbVar.b(hl6Var);
            hl6Var = hl6Var2;
        }
        tgbVar.g();
        hl6 hl6Var3 = (hl6) nobVar.f;
        tgbVar.f = hl6Var3;
        if (hl6Var3 != null) {
            hl6Var3.e = tgbVar;
        }
        tgbVar.e = nobVar;
        nobVar.f = tgbVar;
        hl6 hl6Var4 = (hl6) nobVar.b;
        tgbVar.b = hl6Var4;
        if (((hl6) tgbVar.f) == null) {
            hl6Var4.d = tgbVar;
        }
    }

    @Override // bf3
    public final char b() {
        return '~';
    }

    @Override // bf3
    public final int c() {
        return 2;
    }

    @Override // bf3
    public final int d(af3 af3Var, af3 af3Var2) {
        return (af3Var.g < 2 || af3Var2.g < 2) ? 0 : 2;
    }

    @Override // bf3
    public final char e() {
        return '~';
    }
}
