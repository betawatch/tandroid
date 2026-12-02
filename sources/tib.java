// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tib implements og3 {
    @Override // og3
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        sib sibVar = new sib();
        ym6 ym6Var = (ym6) oqbVar.f;
        while (ym6Var != null && ym6Var != oqbVar2) {
            ym6 ym6Var2 = (ym6) ym6Var.f;
            sibVar.b(ym6Var);
            ym6Var = ym6Var2;
        }
        sibVar.g();
        ym6 ym6Var3 = (ym6) oqbVar.f;
        sibVar.f = ym6Var3;
        if (ym6Var3 != null) {
            ym6Var3.e = sibVar;
        }
        sibVar.e = oqbVar;
        oqbVar.f = sibVar;
        ym6 ym6Var4 = (ym6) oqbVar.b;
        sibVar.b = ym6Var4;
        if (((ym6) sibVar.f) == null) {
            ym6Var4.d = sibVar;
        }
    }

    @Override // og3
    public final char b() {
        return '~';
    }

    @Override // og3
    public final int c() {
        return 2;
    }

    @Override // og3
    public final int d(ng3 ng3Var, ng3 ng3Var2) {
        return (ng3Var.g < 2 || ng3Var2.g < 2) ? 0 : 2;
    }

    @Override // og3
    public final char e() {
        return '~';
    }
}
