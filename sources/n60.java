// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class n60 implements hv7 {
    public static final n60 a = new n60();
    public static final pc4 b = pc4.c("baseAddress");
    public static final pc4 c = pc4.c("size");
    public static final pc4 d = pc4.c("name");
    public static final pc4 e = pc4.c("uuid");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        o03 o03Var = (o03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.g(b, ((h90) o03Var).a);
        h90 h90Var = (h90) o03Var;
        iv7Var.g(c, h90Var.b);
        iv7Var.a(d, h90Var.c);
        String str = h90Var.d;
        iv7Var.a(e, str != null ? str.getBytes(f13.a) : null);
    }
}
