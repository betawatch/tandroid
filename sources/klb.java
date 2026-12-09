// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class klb implements zg3 {
    @Override // zg3
    public final void a(etb etbVar, etb etbVar2, int i) {
        jlb jlbVar = new jlb();
        vo6 vo6Var = (vo6) etbVar.f;
        while (vo6Var != null && vo6Var != etbVar2) {
            vo6 vo6Var2 = (vo6) vo6Var.f;
            jlbVar.b(vo6Var);
            vo6Var = vo6Var2;
        }
        jlbVar.g();
        vo6 vo6Var3 = (vo6) etbVar.f;
        jlbVar.f = vo6Var3;
        if (vo6Var3 != null) {
            vo6Var3.e = jlbVar;
        }
        jlbVar.e = etbVar;
        etbVar.f = jlbVar;
        vo6 vo6Var4 = (vo6) etbVar.b;
        jlbVar.b = vo6Var4;
        if (((vo6) jlbVar.f) == null) {
            vo6Var4.d = jlbVar;
        }
    }

    @Override // zg3
    public final char b() {
        return '~';
    }

    @Override // zg3
    public final int c() {
        return 2;
    }

    @Override // zg3
    public final int d(yg3 yg3Var, yg3 yg3Var2) {
        return (yg3Var.g < 2 || yg3Var2.g < 2) ? 0 : 2;
    }

    @Override // zg3
    public final char e() {
        return '~';
    }
}
