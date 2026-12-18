// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class t9c {
    public static final ThreadLocal a = new ThreadLocal();

    public static ua4 a() {
        ThreadLocal threadLocal = a;
        ua4 ua4Var = (ua4) threadLocal.get();
        if (ua4Var != null) {
            return ua4Var;
        }
        qm0 qm0Var = new qm0(Thread.currentThread());
        threadLocal.set(qm0Var);
        return qm0Var;
    }
}
