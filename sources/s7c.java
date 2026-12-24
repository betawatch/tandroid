// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum s7c extends t9c {
    public s7c() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            d7cVar.l(this);
            d7cVar.c = t9c.a;
            return;
        }
        char d = rl1Var.d();
        r7c r7cVar = t9c.L;
        if (d == 0) {
            d7cVar.m(this);
            d7cVar.f((char) 65533);
            d7cVar.c = r7cVar;
        } else if (d == '-') {
            d7cVar.f(d);
            d7cVar.c = t9c.N;
        } else if (d == '<') {
            d7cVar.c = t9c.O;
        } else {
            d7cVar.f(d);
            d7cVar.c = r7cVar;
        }
    }
}
