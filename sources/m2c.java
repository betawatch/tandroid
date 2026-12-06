// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum m2c extends m4c {
    public m2c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.j()) {
            w1cVar.l(this);
            w1cVar.c = m4c.a;
            return;
        }
        char d = pl1Var.d();
        k2c k2cVar = m4c.L;
        if (d == 0) {
            w1cVar.m(this);
            w1cVar.f((char) 65533);
            w1cVar.c = k2cVar;
        } else {
            if (d == '-') {
                w1cVar.f(d);
                return;
            }
            if (d == '<') {
                w1cVar.c = m4c.O;
            } else if (d != '>') {
                w1cVar.f(d);
                w1cVar.c = k2cVar;
            } else {
                w1cVar.f(d);
                w1cVar.c = m4c.f;
            }
        }
    }
}
