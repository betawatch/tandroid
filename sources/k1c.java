// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class k1c {
    public static final ThreadLocal a = new ThreadLocal();

    public static x74 a() {
        ThreadLocal threadLocal = a;
        x74 x74Var = (x74) threadLocal.get();
        if (x74Var != null) {
            return x74Var;
        }
        am0 am0Var = new am0(Thread.currentThread());
        threadLocal.set(am0Var);
        return am0Var;
    }
}
