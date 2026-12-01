// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class m60 implements gv7 {
    public static final m60 a = new m60();
    public static final qc4 b = qc4.c("execution");
    public static final qc4 c = qc4.c("customAttributes");
    public static final qc4 d = qc4.c("internalKeys");
    public static final qc4 e = qc4.c("background");
    public static final qc4 f = qc4.c("currentProcessDetails");
    public static final qc4 g = qc4.c("appProcessDetails");
    public static final qc4 h = qc4.c("uiOrientation");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        v03 v03Var = (v03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((f90) v03Var).a);
        f90 f90Var = (f90) v03Var;
        hv7Var.a(c, f90Var.b);
        hv7Var.a(d, f90Var.c);
        hv7Var.a(e, f90Var.d);
        hv7Var.a(f, f90Var.e);
        hv7Var.a(g, f90Var.f);
        hv7Var.e(h, f90Var.g);
    }
}
