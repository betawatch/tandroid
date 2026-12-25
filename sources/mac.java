// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class mac {
    public static final ThreadLocal a = new ThreadLocal();

    public static zb4 a() {
        ThreadLocal threadLocal = a;
        zb4 zb4Var = (zb4) threadLocal.get();
        if (zb4Var != null) {
            return zb4Var;
        }
        qn0 qn0Var = new qn0(Thread.currentThread());
        threadLocal.set(qn0Var);
        return qn0Var;
    }
}
