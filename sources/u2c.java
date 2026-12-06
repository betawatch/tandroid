// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum u2c extends m4c {
    public u2c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        r2c r2cVar = m4c.S;
        if (d == 0) {
            w1cVar.m(this);
            w1cVar.f((char) 65533);
            w1cVar.c = r2cVar;
            return;
        }
        if (d == '-') {
            w1cVar.f(d);
            return;
        }
        if (d == '<') {
            w1cVar.f(d);
            w1cVar.c = m4c.V;
        } else if (d == '>') {
            w1cVar.f(d);
            w1cVar.c = m4c.f;
        } else if (d != 65535) {
            w1cVar.f(d);
            w1cVar.c = r2cVar;
        } else {
            w1cVar.l(this);
            w1cVar.c = m4c.a;
        }
    }
}
