// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class hwb {
    public static final ThreadLocal a = new ThreadLocal();

    public static f64 a() {
        ThreadLocal threadLocal = a;
        f64 f64Var = (f64) threadLocal.get();
        if (f64Var != null) {
            return f64Var;
        }
        bl0 bl0Var = new bl0(Thread.currentThread());
        threadLocal.set(bl0Var);
        return bl0Var;
    }
}
