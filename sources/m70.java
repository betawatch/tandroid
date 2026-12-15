// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m70 implements iz7 {
    public static final m70 a = new m70();
    public static final se4 b = se4.c("baseAddress");
    public static final se4 c = se4.c("size");
    public static final se4 d = se4.c("name");
    public static final se4 e = se4.c("uuid");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        b23 b23Var = (b23) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.g(b, ((ga0) b23Var).a);
        ga0 ga0Var = (ga0) b23Var;
        jz7Var.g(c, ga0Var.b);
        jz7Var.a(d, ga0Var.c);
        String str = ga0Var.d;
        jz7Var.a(e, str != null ? str.getBytes(s23.a) : null);
    }
}
