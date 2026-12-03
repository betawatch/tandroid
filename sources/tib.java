// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class tib implements pg3 {
    @Override // pg3
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        sib sibVar = new sib();
        zm6 zm6Var = (zm6) oqbVar.f;
        while (zm6Var != null && zm6Var != oqbVar2) {
            zm6 zm6Var2 = (zm6) zm6Var.f;
            sibVar.b(zm6Var);
            zm6Var = zm6Var2;
        }
        sibVar.g();
        zm6 zm6Var3 = (zm6) oqbVar.f;
        sibVar.f = zm6Var3;
        if (zm6Var3 != null) {
            zm6Var3.e = sibVar;
        }
        sibVar.e = oqbVar;
        oqbVar.f = sibVar;
        zm6 zm6Var4 = (zm6) oqbVar.b;
        sibVar.b = zm6Var4;
        if (((zm6) sibVar.f) == null) {
            zm6Var4.d = sibVar;
        }
    }

    @Override // pg3
    public final char b() {
        return '~';
    }

    @Override // pg3
    public final int c() {
        return 2;
    }

    @Override // pg3
    public final int d(og3 og3Var, og3 og3Var2) {
        return (og3Var.g < 2 || og3Var2.g < 2) ? 0 : 2;
    }

    @Override // pg3
    public final char e() {
        return '~';
    }
}
