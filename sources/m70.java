// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class m70 implements gz7 {
    public static final m70 a = new m70();
    public static final se4 b = se4.c("baseAddress");
    public static final se4 c = se4.c("size");
    public static final se4 d = se4.c("name");
    public static final se4 e = se4.c("uuid");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        b23 b23Var = (b23) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.g(b, ((ga0) b23Var).a);
        ga0 ga0Var = (ga0) b23Var;
        hz7Var.g(c, ga0Var.b);
        hz7Var.a(d, ga0Var.c);
        String str = ga0Var.d;
        hz7Var.a(e, str != null ? str.getBytes(s23.a) : null);
    }
}
