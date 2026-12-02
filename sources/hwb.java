// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
