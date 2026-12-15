// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class d1c {
    public static final ThreadLocal a = new ThreadLocal();

    public static v74 a() {
        ThreadLocal threadLocal = a;
        v74 v74Var = (v74) threadLocal.get();
        if (v74Var != null) {
            return v74Var;
        }
        am0 am0Var = new am0(Thread.currentThread());
        threadLocal.set(am0Var);
        return am0Var;
    }
}
