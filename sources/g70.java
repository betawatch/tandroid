// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g70 implements gx7 {
    public static final g70 a = new g70();
    public static final ud4 b = ud4.c("pc");
    public static final ud4 c = ud4.c("symbol");
    public static final ud4 d = ud4.c("file");
    public static final ud4 e = ud4.c("offset");
    public static final ud4 f = ud4.c("importance");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        k13 k13Var = (k13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.g(b, ((aa0) k13Var).a);
        aa0 aa0Var = (aa0) k13Var;
        hx7Var.a(c, aa0Var.b);
        hx7Var.a(d, aa0Var.c);
        hx7Var.g(e, aa0Var.d);
        hx7Var.e(f, aa0Var.e);
    }
}
