// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class a60 implements gv7 {
    public static final a60 a = new a60();
    public static final qc4 b = qc4.c("arch");
    public static final qc4 c = qc4.c("libraryName");
    public static final qc4 d = qc4.c("buildId");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        e03 e03Var = (e03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((q80) e03Var).a);
        q80 q80Var = (q80) e03Var;
        hv7Var.a(c, q80Var.b);
        hv7Var.a(d, q80Var.c);
    }
}
