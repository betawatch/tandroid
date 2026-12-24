// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum a9c extends t9c {
    public a9c() {
        super("AfterDoctypeName", 53);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        boolean j = rl1Var.j();
        o7c o7cVar = t9c.a;
        if (j) {
            d7cVar.l(this);
            d7cVar.j();
            d7cVar.c = o7cVar;
            return;
        }
        if (rl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            rl1Var.a();
            return;
        }
        if (rl1Var.m('>')) {
            d7cVar.j();
            d7cVar.a(o7cVar);
        } else if (rl1Var.l("PUBLIC")) {
            d7cVar.c = t9c.s0;
        } else if (rl1Var.l("SYSTEM")) {
            d7cVar.c = t9c.y0;
        } else {
            d7cVar.m(this);
            d7cVar.a(t9c.D0);
        }
    }
}
