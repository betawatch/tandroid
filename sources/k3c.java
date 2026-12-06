// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum k3c extends m4c {
    public k3c() {
        super("CommentStartDash", 45);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        m1c m1cVar = w1cVar.n;
        char d = pl1Var.d();
        l3c l3cVar = m4c.k0;
        if (d == 0) {
            w1cVar.m(this);
            m1cVar.e.append((char) 65533);
            w1cVar.c = l3cVar;
            return;
        }
        if (d == '-') {
            w1cVar.c = m4c.j0;
            return;
        }
        h2c h2cVar = m4c.a;
        if (d == '>') {
            w1cVar.m(this);
            w1cVar.i();
            w1cVar.c = h2cVar;
        } else if (d != 65535) {
            m1cVar.e.append(d);
            w1cVar.c = l3cVar;
        } else {
            w1cVar.l(this);
            w1cVar.i();
            w1cVar.c = h2cVar;
        }
    }
}
