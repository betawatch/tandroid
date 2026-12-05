// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class b70 implements gx7 {
    public static final b70 a = new b70();
    public static final ud4 b = ud4.c("baseAddress");
    public static final ud4 c = ud4.c("size");
    public static final ud4 d = ud4.c("name");
    public static final ud4 e = ud4.c("uuid");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        h13 h13Var = (h13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.g(b, ((v90) h13Var).a);
        v90 v90Var = (v90) h13Var;
        hx7Var.g(c, v90Var.b);
        hx7Var.a(d, v90Var.c);
        String str = v90Var.d;
        hx7Var.a(e, str != null ? str.getBytes(y13.a) : null);
    }
}
