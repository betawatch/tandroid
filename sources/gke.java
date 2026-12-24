// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class gke {
    public static final Object a(k23 k23Var, Object obj, Object obj2, q15 q15Var, x13 x13Var) {
        Object c = g6e.c(k23Var, obj2);
        try {
            s9b s9bVar = new s9b(x13Var, k23Var);
            wsc.a(2, q15Var);
            Object invoke = q15Var.invoke(obj, s9bVar);
            g6e.a(k23Var, c);
            if (invoke == t23.a) {
                x13Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            g6e.a(k23Var, c);
            throw th;
        }
    }
}
