// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
