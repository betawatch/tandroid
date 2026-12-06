// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum k2c extends m4c {
    public k2c() {
        super("ScriptDataEscaped", 21);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.j()) {
            w1cVar.l(this);
            w1cVar.c = m4c.a;
            return;
        }
        char i = pl1Var.i();
        if (i == 0) {
            w1cVar.m(this);
            pl1Var.a();
            w1cVar.f((char) 65533);
        } else if (i == '-') {
            w1cVar.f('-');
            w1cVar.a(m4c.M);
        } else if (i != '<') {
            w1cVar.h(pl1Var.g('-', '<', 0));
        } else {
            w1cVar.a(m4c.O);
        }
    }
}
