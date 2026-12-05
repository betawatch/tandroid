// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gkb implements og3 {
    @Override // og3
    public final void a(bsb bsbVar, bsb bsbVar2, int i) {
        fkb fkbVar = new fkb();
        jn6 jn6Var = (jn6) bsbVar.f;
        while (jn6Var != null && jn6Var != bsbVar2) {
            jn6 jn6Var2 = (jn6) jn6Var.f;
            fkbVar.b(jn6Var);
            jn6Var = jn6Var2;
        }
        fkbVar.g();
        jn6 jn6Var3 = (jn6) bsbVar.f;
        fkbVar.f = jn6Var3;
        if (jn6Var3 != null) {
            jn6Var3.e = fkbVar;
        }
        fkbVar.e = bsbVar;
        bsbVar.f = fkbVar;
        jn6 jn6Var4 = (jn6) bsbVar.b;
        fkbVar.b = jn6Var4;
        if (((jn6) fkbVar.f) == null) {
            jn6Var4.d = fkbVar;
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
