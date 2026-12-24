// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum s8c extends t9c {
    public s8c() {
        super("Comment", 46);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        t6c t6cVar = d7cVar.n;
        char i = rl1Var.i();
        if (i == 0) {
            d7cVar.m(this);
            rl1Var.a();
            t6cVar.e.append((char) 65533);
        } else if (i == '-') {
            d7cVar.a(t9c.l0);
        } else {
            if (i != 65535) {
                t6cVar.e.append(rl1Var.g('-', 0));
                return;
            }
            d7cVar.l(this);
            d7cVar.i();
            d7cVar.c = t9c.a;
        }
    }
}
