// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class m2e {
    public static final Object a(jz2 jz2Var, Object obj, Object obj2, av4 av4Var, wy2 wy2Var) {
        Object c = xod.c(jz2Var, obj2);
        try {
            zva zvaVar = new zva(wy2Var, jz2Var);
            rdc.a(2, av4Var);
            Object invoke = av4Var.invoke(obj, zvaVar);
            xod.a(jz2Var, c);
            if (invoke == sz2.a) {
                wy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            xod.a(jz2Var, c);
            throw th;
        }
    }
}
