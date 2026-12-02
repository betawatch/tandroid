// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
