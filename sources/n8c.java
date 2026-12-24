// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum n8c extends t9c {
    public n8c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        o7c o7cVar = t9c.a;
        if (d == '>') {
            d7cVar.i.l = true;
            d7cVar.k();
            d7cVar.c = o7cVar;
        } else if (d == 65535) {
            d7cVar.l(this);
            d7cVar.c = o7cVar;
        } else {
            d7cVar.m(this);
            rl1Var.q();
            d7cVar.c = t9c.X;
        }
    }
}
