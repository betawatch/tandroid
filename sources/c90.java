// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c90 implements iz7 {
    public static final c90 a = new c90();
    public static final se4 b = se4.c("processName");
    public static final se4 c = se4.c("pid");
    public static final se4 d = se4.c("importance");
    public static final se4 e = se4.c("defaultProcess");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        jx8 jx8Var = (jx8) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, jx8Var.a);
        jz7Var.e(c, jx8Var.b);
        jz7Var.e(d, jx8Var.c);
        jz7Var.d(e, jx8Var.d);
    }
}
