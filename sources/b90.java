// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b90 implements gz7 {
    public static final b90 a = new b90();
    public static final se4 b = se4.c("performance");
    public static final se4 c = se4.c("crashlytics");
    public static final se4 d = se4.c("sessionSamplingRate");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        o93 o93Var = (o93) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, o93Var.a);
        hz7Var.a(c, o93Var.b);
        hz7Var.f(d, o93Var.c);
    }
}
