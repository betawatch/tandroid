// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cye {
    public static final ThreadLocal a = new ThreadLocal();

    public static n44 a() {
        ThreadLocal threadLocal = a;
        n44 n44Var = (n44) threadLocal.get();
        if (n44Var != null) {
            return n44Var;
        }
        im0 im0Var = new im0(Thread.currentThread());
        threadLocal.set(im0Var);
        return im0Var;
    }
}
