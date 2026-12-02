// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class aib implements vf3 {
    @Override // vf3
    public final void a(vpb vpbVar, vpb vpbVar2, int i) {
        zhb zhbVar = new zhb();
        em6 em6Var = (em6) vpbVar.f;
        while (em6Var != null && em6Var != vpbVar2) {
            em6 em6Var2 = (em6) em6Var.f;
            zhbVar.b(em6Var);
            em6Var = em6Var2;
        }
        zhbVar.g();
        em6 em6Var3 = (em6) vpbVar.f;
        zhbVar.f = em6Var3;
        if (em6Var3 != null) {
            em6Var3.e = zhbVar;
        }
        zhbVar.e = vpbVar;
        vpbVar.f = zhbVar;
        em6 em6Var4 = (em6) vpbVar.b;
        zhbVar.b = em6Var4;
        if (((em6) zhbVar.f) == null) {
            em6Var4.d = zhbVar;
        }
    }

    @Override // vf3
    public final char b() {
        return '~';
    }

    @Override // vf3
    public final int c() {
        return 2;
    }

    @Override // vf3
    public final int d(uf3 uf3Var, uf3 uf3Var2) {
        return (uf3Var.g < 2 || uf3Var2.g < 2) ? 0 : 2;
    }

    @Override // vf3
    public final char e() {
        return '~';
    }
}
