// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum e9c extends t9c {
    public e9c() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        u6c u6cVar = d7cVar.m;
        char d = rl1Var.d();
        if (d == 0) {
            d7cVar.m(this);
            u6cVar.f.append((char) 65533);
            return;
        }
        if (d == '\'') {
            d7cVar.c = t9c.w0;
            return;
        }
        o7c o7cVar = t9c.a;
        if (d == '>') {
            d7cVar.m(this);
            d7cVar.j();
            d7cVar.c = o7cVar;
        } else {
            if (d != 65535) {
                u6cVar.f.append(d);
                return;
            }
            d7cVar.l(this);
            d7cVar.j();
            d7cVar.c = o7cVar;
        }
    }
}
