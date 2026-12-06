// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum f3c extends m4c {
    public f3c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        x2c x2cVar = m4c.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            w1cVar.c = x2cVar;
            return;
        }
        if (d == '/') {
            w1cVar.c = m4c.f0;
            return;
        }
        h2c h2cVar = m4c.a;
        if (d == '>') {
            w1cVar.k();
            w1cVar.c = h2cVar;
        } else if (d == 65535) {
            w1cVar.l(this);
            w1cVar.c = h2cVar;
        } else {
            w1cVar.m(this);
            pl1Var.q();
            w1cVar.c = x2cVar;
        }
    }
}
