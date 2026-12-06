// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum q3c extends m4c {
    public q3c() {
        super("Doctype", 50);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        r3c r3cVar = m4c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            w1cVar.c = r3cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                w1cVar.m(this);
                w1cVar.c = r3cVar;
                return;
            }
            w1cVar.l(this);
        }
        w1cVar.m(this);
        w1cVar.m.s();
        w1cVar.j();
        w1cVar.c = m4c.a;
    }
}
