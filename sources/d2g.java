// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class d2g {
    public static final Object a(b23 b23Var, Object obj, Object obj2, j15 j15Var, o13 o13Var) {
        Object c = bof.c(b23Var, obj2);
        try {
            m8b m8bVar = new m8b(o13Var, b23Var);
            oae.a(2, j15Var);
            Object invoke = j15Var.invoke(obj, m8bVar);
            bof.a(b23Var, c);
            if (invoke == k23.a) {
                o13Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            bof.a(b23Var, c);
            throw th;
        }
    }
}
