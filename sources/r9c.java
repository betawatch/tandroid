// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum r9c extends t9c {
    public r9c() {
        super("TagOpen", 7);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i == '!') {
            d7cVar.a(t9c.h0);
            return;
        }
        if (i == '/') {
            d7cVar.a(t9c.n);
            return;
        }
        if (i == '?') {
            d7cVar.a(t9c.g0);
            return;
        }
        if (rl1Var.o()) {
            d7cVar.d(true);
            d7cVar.c = t9c.r;
        } else {
            d7cVar.m(this);
            d7cVar.f('<');
            d7cVar.c = t9c.a;
        }
    }
}
