// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum r2c extends m4c {
    public r2c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char i = pl1Var.i();
        if (i == 0) {
            w1cVar.m(this);
            pl1Var.a();
            w1cVar.f((char) 65533);
        } else if (i == '-') {
            w1cVar.f(i);
            w1cVar.a(m4c.T);
        } else if (i == '<') {
            w1cVar.f(i);
            w1cVar.a(m4c.V);
        } else if (i != 65535) {
            w1cVar.h(pl1Var.g('-', '<', 0));
        } else {
            w1cVar.l(this);
            w1cVar.c = m4c.a;
        }
    }
}
