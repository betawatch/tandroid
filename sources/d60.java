// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d60 implements us7 {
    public static final d60 a = new d60();
    public static final ob4 b = ob4.c("baseAddress");
    public static final ob4 c = ob4.c("size");
    public static final ob4 d = ob4.c("name");
    public static final ob4 e = ob4.c("uuid");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        uz2 uz2Var = (uz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.g(b, ((x80) uz2Var).a);
        x80 x80Var = (x80) uz2Var;
        vs7Var.g(c, x80Var.b);
        vs7Var.a(d, x80Var.c);
        String str = x80Var.d;
        vs7Var.a(e, str != null ? str.getBytes(l03.a) : null);
    }
}
