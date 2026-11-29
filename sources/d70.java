// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d70 implements et7 {
    public static final d70 a = new d70();
    public static final vb4 b = vb4.c("baseAddress");
    public static final vb4 c = vb4.c("size");
    public static final vb4 d = vb4.c("name");
    public static final vb4 e = vb4.c("uuid");

    @Override // q44
    public final void a(Object obj, Object obj2) {
        q03 q03Var = (q03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.g(b, ((x90) q03Var).a);
        x90 x90Var = (x90) q03Var;
        ft7Var.g(c, x90Var.b);
        ft7Var.a(d, x90Var.c);
        String str = x90Var.d;
        ft7Var.a(e, str != null ? str.getBytes(h13.a) : null);
    }
}
