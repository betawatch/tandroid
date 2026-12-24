// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum n9c extends t9c {
    public n9c() {
        super("BogusDoctype", 65);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        o7c o7cVar = t9c.a;
        if (d == '>') {
            d7cVar.j();
            d7cVar.c = o7cVar;
        } else {
            if (d != 65535) {
                return;
            }
            d7cVar.j();
            d7cVar.c = o7cVar;
        }
    }
}
