// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class n3g {
    public static final Object a(c23 c23Var, Object obj, Object obj2, k15 k15Var, p13 p13Var) {
        Object c = opf.c(c23Var, obj2);
        try {
            l9b l9bVar = new l9b(p13Var, c23Var);
            ace.a(2, k15Var);
            Object invoke = k15Var.invoke(obj, l9bVar);
            opf.a(c23Var, c);
            if (invoke == l23.a) {
                p13Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            opf.a(c23Var, c);
            throw th;
        }
    }
}
