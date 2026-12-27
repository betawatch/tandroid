// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ptd {
    public static final ThreadLocal a = new ThreadLocal();

    public static tb4 a() {
        ThreadLocal threadLocal = a;
        tb4 tb4Var = (tb4) threadLocal.get();
        if (tb4Var != null) {
            return tb4Var;
        }
        nn0 nn0Var = new nn0(Thread.currentThread());
        threadLocal.set(nn0Var);
        return nn0Var;
    }
}
