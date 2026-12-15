// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class u80 implements gz7 {
    public static final u80 a = new u80();
    public static final se4 b = new se4("currentCacheSizeBytes", o40.o(o40.n(t59.class, new ty(1))));
    public static final se4 c = new se4("maxCacheSizeBytes", o40.o(o40.n(t59.class, new ty(2))));

    @Override // m64
    public final void a(Object obj, Object obj2) {
        cfb cfbVar = (cfb) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.g(b, cfbVar.a);
        hz7Var.g(c, cfbVar.b);
    }
}
