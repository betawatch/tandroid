// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class m1e {
    public static final Object a(qy2 qy2Var, Object obj, Object obj2, gu4 gu4Var, dy2 dy2Var) {
        Object c = xnd.c(qy2Var, obj2);
        try {
            gva gvaVar = new gva(dy2Var, qy2Var);
            wcc.a(2, gu4Var);
            Object invoke = gu4Var.invoke(obj, gvaVar);
            xnd.a(qy2Var, c);
            if (invoke == zy2.a) {
                dy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            xnd.a(qy2Var, c);
            throw th;
        }
    }
}
