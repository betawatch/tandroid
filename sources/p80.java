// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p80 implements mz7 {
    public static final p80 a = new p80();
    public static final kf4 b = kf4.c("rolloutVariant");
    public static final kf4 c = kf4.c("parameterKey");
    public static final kf4 d = kf4.c("parameterValue");
    public static final kf4 e = kf4.c("templateVersion");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        r13 r13Var = (r13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((kb0) r13Var).a);
        kb0 kb0Var = (kb0) r13Var;
        nz7Var.a(c, kb0Var.b);
        nz7Var.a(d, kb0Var.c);
        nz7Var.g(e, kb0Var.d);
    }
}
