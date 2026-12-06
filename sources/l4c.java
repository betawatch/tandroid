// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum l4c extends m4c {
    public l4c() {
        super("EndTagOpen", 8);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        boolean j = pl1Var.j();
        h2c h2cVar = m4c.a;
        if (j) {
            w1cVar.l(this);
            w1cVar.h("</");
            w1cVar.c = h2cVar;
        } else if (pl1Var.o()) {
            w1cVar.d(false);
            w1cVar.c = m4c.r;
        } else if (pl1Var.m('>')) {
            w1cVar.m(this);
            w1cVar.a(h2cVar);
        } else {
            w1cVar.m(this);
            w1cVar.a(m4c.g0);
        }
    }
}
