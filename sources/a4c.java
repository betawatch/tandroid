// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum a4c extends m4c {
    public a4c() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 59);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            return;
        }
        if (d == '\"') {
            w1cVar.m(this);
            w1cVar.c = m4c.A0;
            return;
        }
        if (d == '\'') {
            w1cVar.m(this);
            w1cVar.c = m4c.B0;
            return;
        }
        h2c h2cVar = m4c.a;
        if (d == '>') {
            w1cVar.j();
            w1cVar.c = h2cVar;
        } else if (d != 65535) {
            w1cVar.m(this);
            w1cVar.c = m4c.D0;
        } else {
            w1cVar.l(this);
            w1cVar.j();
            w1cVar.c = h2cVar;
        }
    }
}
