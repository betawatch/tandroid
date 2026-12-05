// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class e6f {
    public static final xk9 a(Throwable th) {
        th.getClass();
        return new xk9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof xk9) {
            throw ((xk9) obj).a;
        }
    }
}
