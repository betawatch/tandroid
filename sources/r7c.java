// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum r7c extends t9c {
    public r7c() {
        super("ScriptDataEscaped", 21);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            d7cVar.l(this);
            d7cVar.c = t9c.a;
            return;
        }
        char i = rl1Var.i();
        if (i == 0) {
            d7cVar.m(this);
            rl1Var.a();
            d7cVar.f((char) 65533);
        } else if (i == '-') {
            d7cVar.f('-');
            d7cVar.a(t9c.M);
        } else if (i != '<') {
            d7cVar.h(rl1Var.g('-', '<', 0));
        } else {
            d7cVar.a(t9c.O);
        }
    }
}
