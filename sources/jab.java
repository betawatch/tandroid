// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jab implements gf3 {
    @Override // gf3
    public final void a(ure ureVar, ure ureVar2, int i) {
        iab iabVar = new iab();
        wk6 wk6Var = (wk6) ureVar.f;
        while (wk6Var != null && wk6Var != ureVar2) {
            wk6 wk6Var2 = (wk6) wk6Var.f;
            iabVar.b(wk6Var);
            wk6Var = wk6Var2;
        }
        iabVar.g();
        wk6 wk6Var3 = (wk6) ureVar.f;
        iabVar.f = wk6Var3;
        if (wk6Var3 != null) {
            wk6Var3.e = iabVar;
        }
        iabVar.e = ureVar;
        ureVar.f = iabVar;
        wk6 wk6Var4 = (wk6) ureVar.b;
        iabVar.b = wk6Var4;
        if (((wk6) iabVar.f) == null) {
            wk6Var4.d = iabVar;
        }
    }

    @Override // gf3
    public final char b() {
        return '~';
    }

    @Override // gf3
    public final int c() {
        return 2;
    }

    @Override // gf3
    public final int d(ff3 ff3Var, ff3 ff3Var2) {
        return (ff3Var.g < 2 || ff3Var2.g < 2) ? 0 : 2;
    }

    @Override // gf3
    public final char e() {
        return '~';
    }
}
