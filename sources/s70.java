// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class s70 implements gz7 {
    public static final s70 a = new s70();
    public static final se4 b = se4.c("processName");
    public static final se4 c = se4.c("pid");
    public static final se4 d = se4.c("importance");
    public static final se4 e = se4.c("defaultProcess");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        h23 h23Var = (h23) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, ((ma0) h23Var).a);
        ma0 ma0Var = (ma0) h23Var;
        hz7Var.e(c, ma0Var.b);
        hz7Var.e(d, ma0Var.c);
        hz7Var.d(e, ma0Var.d);
    }
}
