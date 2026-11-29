// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class fub {
    public static final ThreadLocal a = new ThreadLocal();

    public static d64 a() {
        ThreadLocal threadLocal = a;
        d64 d64Var = (d64) threadLocal.get();
        if (d64Var != null) {
            return d64Var;
        }
        ql0 ql0Var = new ql0(Thread.currentThread());
        threadLocal.set(ql0Var);
        return ql0Var;
    }
}
