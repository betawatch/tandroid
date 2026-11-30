// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class avb {
    public static final ThreadLocal a = new ThreadLocal();

    public static k54 a() {
        ThreadLocal threadLocal = a;
        k54 k54Var = (k54) threadLocal.get();
        if (k54Var != null) {
            return k54Var;
        }
        qk0 qk0Var = new qk0(Thread.currentThread());
        threadLocal.set(qk0Var);
        return qk0Var;
    }
}
