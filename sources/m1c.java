// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class m1c {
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
