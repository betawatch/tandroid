// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class fwb {
    public static final ThreadLocal a = new ThreadLocal();

    public static g64 a() {
        ThreadLocal threadLocal = a;
        g64 g64Var = (g64) threadLocal.get();
        if (g64Var != null) {
            return g64Var;
        }
        bl0 bl0Var = new bl0(Thread.currentThread());
        threadLocal.set(bl0Var);
        return bl0Var;
    }
}
