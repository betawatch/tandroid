// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class c90 implements gz7 {
    public static final c90 a = new c90();
    public static final se4 b = se4.c("processName");
    public static final se4 c = se4.c("pid");
    public static final se4 d = se4.c("importance");
    public static final se4 e = se4.c("defaultProcess");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        hx8 hx8Var = (hx8) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, hx8Var.a);
        hz7Var.e(c, hx8Var.b);
        hz7Var.e(d, hx8Var.c);
        hz7Var.d(e, hx8Var.d);
    }
}
