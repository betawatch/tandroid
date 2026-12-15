// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rre implements gz7 {
    public static final rre a = new rre();
    public static final se4 b = new se4("maxMs", o40.o(l4c.p(zxd.class, new uvd(1))));
    public static final se4 c = new se4("minMs", o40.o(l4c.p(zxd.class, new uvd(2))));
    public static final se4 d = new se4("avgMs", o40.o(l4c.p(zxd.class, new uvd(3))));
    public static final se4 e = new se4("firstQuartileMs", o40.o(l4c.p(zxd.class, new uvd(4))));
    public static final se4 f = new se4("medianMs", o40.o(l4c.p(zxd.class, new uvd(5))));
    public static final se4 g = new se4("thirdQuartileMs", o40.o(l4c.p(zxd.class, new uvd(6))));

    @Override // m64
    public final void a(Object obj, Object obj2) {
        vif vifVar = (vif) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, vifVar.a);
        hz7Var.a(c, vifVar.b);
        hz7Var.a(d, vifVar.c);
        hz7Var.a(e, vifVar.d);
        hz7Var.a(f, vifVar.e);
        hz7Var.a(g, vifVar.f);
    }
}
