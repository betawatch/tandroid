// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum m8c extends t9c {
    public m8c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        e8c e8cVar = t9c.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            d7cVar.c = e8cVar;
            return;
        }
        if (d == '/') {
            d7cVar.c = t9c.f0;
            return;
        }
        o7c o7cVar = t9c.a;
        if (d == '>') {
            d7cVar.k();
            d7cVar.c = o7cVar;
        } else if (d == 65535) {
            d7cVar.l(this);
            d7cVar.c = o7cVar;
        } else {
            d7cVar.m(this);
            rl1Var.q();
            d7cVar.c = e8cVar;
        }
    }
}
