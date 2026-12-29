// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class cpe {
    public static final ThreadLocal a = new ThreadLocal();

    public static g84 a() {
        ThreadLocal threadLocal = a;
        g84 g84Var = (g84) threadLocal.get();
        if (g84Var != null) {
            return g84Var;
        }
        rm0 rm0Var = new rm0(Thread.currentThread());
        threadLocal.set(rm0Var);
        return rm0Var;
    }
}
