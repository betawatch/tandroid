// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum u7c extends t9c {
    public u7c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            d7cVar.e();
            d7cVar.h.append(rl1Var.i());
            d7cVar.h("<" + rl1Var.i());
            d7cVar.a(t9c.R);
            return;
        }
        if (rl1Var.m('/')) {
            d7cVar.e();
            d7cVar.a(t9c.P);
        } else {
            d7cVar.f('<');
            d7cVar.c = t9c.L;
        }
    }
}
