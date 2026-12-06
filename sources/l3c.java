// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum l3c extends m4c {
    public l3c() {
        super("Comment", 46);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        m1c m1cVar = w1cVar.n;
        char i = pl1Var.i();
        if (i == 0) {
            w1cVar.m(this);
            pl1Var.a();
            m1cVar.e.append((char) 65533);
        } else if (i == '-') {
            w1cVar.a(m4c.l0);
        } else {
            if (i != 65535) {
                m1cVar.e.append(pl1Var.g('-', 0));
                return;
            }
            w1cVar.l(this);
            w1cVar.i();
            w1cVar.c = m4c.a;
        }
    }
}
