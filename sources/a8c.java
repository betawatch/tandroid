// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum a8c extends t9c {
    public a8c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        y7c y7cVar = t9c.S;
        if (d == 0) {
            d7cVar.m(this);
            d7cVar.f((char) 65533);
            d7cVar.c = y7cVar;
        } else if (d == '-') {
            d7cVar.f(d);
            d7cVar.c = t9c.U;
        } else if (d == '<') {
            d7cVar.f(d);
            d7cVar.c = t9c.V;
        } else if (d != 65535) {
            d7cVar.f(d);
            d7cVar.c = y7cVar;
        } else {
            d7cVar.l(this);
            d7cVar.c = t9c.a;
        }
    }
}
