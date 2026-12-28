// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class eme {
    public static final ThreadLocal a = new ThreadLocal();

    public static f84 a() {
        ThreadLocal threadLocal = a;
        f84 f84Var = (f84) threadLocal.get();
        if (f84Var != null) {
            return f84Var;
        }
        rm0 rm0Var = new rm0(Thread.currentThread());
        threadLocal.set(rm0Var);
        return rm0Var;
    }
}
