// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class b4e {
    public static final Object a(jz2 jz2Var, Object obj, Object obj2, jv4 jv4Var, wy2 wy2Var) {
        Object c = mqd.c(jz2Var, obj2);
        try {
            mxa mxaVar = new mxa(wy2Var, jz2Var);
            gfc.a(2, jv4Var);
            Object invoke = jv4Var.invoke(obj, mxaVar);
            mqd.a(jz2Var, c);
            if (invoke == sz2.a) {
                wy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            mqd.a(jz2Var, c);
            throw th;
        }
    }
}
