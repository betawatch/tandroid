// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n60 implements gv7 {
    public static final n60 a = new n60();
    public static final qc4 b = qc4.c("baseAddress");
    public static final qc4 c = qc4.c("size");
    public static final qc4 d = qc4.c("name");
    public static final qc4 e = qc4.c("uuid");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        o03 o03Var = (o03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.g(b, ((h90) o03Var).a);
        h90 h90Var = (h90) o03Var;
        hv7Var.g(c, h90Var.b);
        hv7Var.a(d, h90Var.c);
        String str = h90Var.d;
        hv7Var.a(e, str != null ? str.getBytes(f13.a) : null);
    }
}
