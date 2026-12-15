// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class o1c {
    public static final ThreadLocal a = new ThreadLocal();

    public static y74 a() {
        ThreadLocal threadLocal = a;
        y74 y74Var = (y74) threadLocal.get();
        if (y74Var != null) {
            return y74Var;
        }
        am0 am0Var = new am0(Thread.currentThread());
        threadLocal.set(am0Var);
        return am0Var;
    }
}
