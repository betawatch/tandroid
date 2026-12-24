// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dme implements m08 {
    public static final dme a = new dme();
    public static final pe4 b = new pe4("logEventKey", o40.o(m0c.p(m1e.class, new gzd(1))));
    public static final pe4 c = new pe4("eventCount", o40.o(m0c.p(m1e.class, new gzd(2))));
    public static final pe4 d = new pe4("inferenceDurationStats", o40.o(m0c.p(m1e.class, new gzd(3))));

    @Override // k64
    public final void a(Object obj, Object obj2) {
        vbe vbeVar = (vbe) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, vbeVar.a);
        n08Var.a(c, vbeVar.b);
        n08Var.a(d, vbeVar.c);
    }
}
