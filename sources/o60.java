// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class o60 implements gx7 {
    public static final o60 a = new o60();
    public static final ud4 b = ud4.c("arch");
    public static final ud4 c = ud4.c("libraryName");
    public static final ud4 d = ud4.c("buildId");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        x03 x03Var = (x03) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ((e90) x03Var).a);
        e90 e90Var = (e90) x03Var;
        hx7Var.a(c, e90Var.b);
        hx7Var.a(d, e90Var.c);
    }
}
