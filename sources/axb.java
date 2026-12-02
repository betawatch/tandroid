// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
