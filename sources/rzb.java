// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rzb {
    public static final ThreadLocal a = new ThreadLocal();

    public static i74 a() {
        ThreadLocal threadLocal = a;
        i74 i74Var = (i74) threadLocal.get();
        if (i74Var != null) {
            return i74Var;
        }
        zl0 zl0Var = new zl0(Thread.currentThread());
        threadLocal.set(zl0Var);
        return zl0Var;
    }
}
