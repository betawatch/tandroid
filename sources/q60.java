// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q60 implements gv7 {
    public static final q60 a = new q60();
    public static final qc4 b = qc4.c("name");
    public static final qc4 c = qc4.c("code");
    public static final qc4 d = qc4.c("address");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        q03 q03Var = (q03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((j90) q03Var).a);
        j90 j90Var = (j90) q03Var;
        hv7Var.a(c, j90Var.b);
        hv7Var.g(d, j90Var.c);
    }
}
