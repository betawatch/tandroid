// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sib implements og3 {
    @Override // og3
    public final void a(nqb nqbVar, nqb nqbVar2, int i) {
        rib ribVar = new rib();
        xm6 xm6Var = (xm6) nqbVar.f;
        while (xm6Var != null && xm6Var != nqbVar2) {
            xm6 xm6Var2 = (xm6) xm6Var.f;
            ribVar.b(xm6Var);
            xm6Var = xm6Var2;
        }
        ribVar.g();
        xm6 xm6Var3 = (xm6) nqbVar.f;
        ribVar.f = xm6Var3;
        if (xm6Var3 != null) {
            xm6Var3.e = ribVar;
        }
        ribVar.e = nqbVar;
        nqbVar.f = ribVar;
        xm6 xm6Var4 = (xm6) nqbVar.b;
        ribVar.b = xm6Var4;
        if (((xm6) ribVar.f) == null) {
            xm6Var4.d = ribVar;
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
