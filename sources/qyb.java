// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class qyb {
    public static final ThreadLocal a = new ThreadLocal();

    public static a74 a() {
        ThreadLocal threadLocal = a;
        a74 a74Var = (a74) threadLocal.get();
        if (a74Var != null) {
            return a74Var;
        }
        ol0 ol0Var = new ol0(Thread.currentThread());
        threadLocal.set(ol0Var);
        return ol0Var;
    }
}
