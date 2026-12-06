// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum k4c extends m4c {
    public k4c() {
        super("TagOpen", 7);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char i = pl1Var.i();
        if (i == '!') {
            w1cVar.a(m4c.h0);
            return;
        }
        if (i == '/') {
            w1cVar.a(m4c.n);
            return;
        }
        if (i == '?') {
            w1cVar.a(m4c.g0);
            return;
        }
        if (pl1Var.o()) {
            w1cVar.d(true);
            w1cVar.c = m4c.r;
        } else {
            w1cVar.m(this);
            w1cVar.f('<');
            w1cVar.c = m4c.a;
        }
    }
}
