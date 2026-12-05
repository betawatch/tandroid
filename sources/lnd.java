// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class lnd {
    public static final ct8 a;
    public static final ct8 b;
    public static final ct8 c;
    public static final ct8 d;
    public static final ct8 e;
    public static final u44 f = new u44(false);
    public static final u44 g = new u44(true);

    static {
        byte b2 = 19;
        a = new ct8("COMPLETING_ALREADY", b2);
        b = new ct8("COMPLETING_WAITING_CHILDREN", b2);
        c = new ct8("COMPLETING_RETRY", b2);
        d = new ct8("TOO_LATE_TO_CANCEL", b2);
        e = new ct8("SEALED", b2);
    }

    public static final Object a(Object obj) {
        kt5 kt5Var = obj instanceof kt5 ? (kt5) obj : null;
        return kt5Var != null ? kt5Var.a : obj;
    }
}
