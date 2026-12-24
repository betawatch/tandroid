// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum s9c extends t9c {
    public s9c() {
        super("EndTagOpen", 8);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        boolean j = rl1Var.j();
        o7c o7cVar = t9c.a;
        if (j) {
            d7cVar.l(this);
            d7cVar.h("</");
            d7cVar.c = o7cVar;
        } else if (rl1Var.o()) {
            d7cVar.d(false);
            d7cVar.c = t9c.r;
        } else if (rl1Var.m('>')) {
            d7cVar.m(this);
            d7cVar.a(o7cVar);
        } else {
            d7cVar.m(this);
            d7cVar.a(t9c.g0);
        }
    }
}
