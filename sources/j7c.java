// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum j7c extends t9c {
    public j7c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            d7cVar.d(false);
            d7cVar.c = t9c.F;
        } else {
            d7cVar.h("</");
            d7cVar.c = t9c.e;
        }
    }
}
