// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ose implements gz7 {
    public static final ose a = new ose();
    public static final se4 b = new se4("detectorOptions", o40.o(l4c.q(e0e.class, new wyd(1))));
    public static final se4 c = new se4("errorCodes", o40.o(l4c.q(e0e.class, new wyd(2))));
    public static final se4 d = new se4("totalInitializationMs", o40.o(l4c.q(e0e.class, new wyd(3))));
    public static final se4 e = new se4("loggingInitializationMs", o40.o(l4c.q(e0e.class, new wyd(4))));
    public static final se4 f = new se4("otherErrors", o40.o(l4c.q(e0e.class, new wyd(5))));

    @Override // m64
    public final void a(Object obj, Object obj2) {
        tcf tcfVar = (tcf) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, tcfVar.a);
        hz7Var.a(c, tcfVar.b);
        hz7Var.a(d, null);
        hz7Var.a(e, null);
        hz7Var.a(f, null);
    }
}
