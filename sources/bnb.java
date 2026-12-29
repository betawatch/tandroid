// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bnb implements bi3 {
    @Override // bi3
    public final void a(nie nieVar, nie nieVar2, int i) {
        anb anbVar = new anb();
        rq6 rq6Var = (rq6) nieVar.f;
        while (rq6Var != null && rq6Var != nieVar2) {
            rq6 rq6Var2 = (rq6) rq6Var.f;
            anbVar.b(rq6Var);
            rq6Var = rq6Var2;
        }
        anbVar.g();
        rq6 rq6Var3 = (rq6) nieVar.f;
        anbVar.f = rq6Var3;
        if (rq6Var3 != null) {
            rq6Var3.e = anbVar;
        }
        anbVar.e = nieVar;
        nieVar.f = anbVar;
        rq6 rq6Var4 = (rq6) nieVar.b;
        anbVar.b = rq6Var4;
        if (((rq6) anbVar.f) == null) {
            rq6Var4.d = anbVar;
        }
    }

    @Override // bi3
    public final char b() {
        return '~';
    }

    @Override // bi3
    public final int c() {
        return 2;
    }

    @Override // bi3
    public final int d(ai3 ai3Var, ai3 ai3Var2) {
        return (ai3Var.g < 2 || ai3Var2.g < 2) ? 0 : 2;
    }

    @Override // bi3
    public final char e() {
        return '~';
    }
}
