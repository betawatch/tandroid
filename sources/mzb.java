// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mzb {
    public static final ThreadLocal a = new ThreadLocal();

    public static h74 a() {
        ThreadLocal threadLocal = a;
        h74 h74Var = (h74) threadLocal.get();
        if (h74Var != null) {
            return h74Var;
        }
        am0 am0Var = new am0(Thread.currentThread());
        threadLocal.set(am0Var);
        return am0Var;
    }
}
