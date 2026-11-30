// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class stb {
    public static final ThreadLocal a = new ThreadLocal();

    public static i54 a() {
        ThreadLocal threadLocal = a;
        i54 i54Var = (i54) threadLocal.get();
        if (i54Var != null) {
            return i54Var;
        }
        qk0 qk0Var = new qk0(Thread.currentThread());
        threadLocal.set(qk0Var);
        return qk0Var;
    }
}
