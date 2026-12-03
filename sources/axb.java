// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class axb {
    public static final ThreadLocal a = new ThreadLocal();

    public static a74 a() {
        ThreadLocal threadLocal = a;
        a74 a74Var = (a74) threadLocal.get();
        if (a74Var != null) {
            return a74Var;
        }
        nl0 nl0Var = new nl0(Thread.currentThread());
        threadLocal.set(nl0Var);
        return nl0Var;
    }
}
