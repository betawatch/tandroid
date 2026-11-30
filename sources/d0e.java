// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class d0e {
    public static final Object a(xx2 xx2Var, Object obj, Object obj2, kt4 kt4Var, kx2 kx2Var) {
        Object c = smd.c(xx2Var, obj2);
        try {
            bua buaVar = new bua(kx2Var, xx2Var);
            pbc.a(2, kt4Var);
            Object invoke = kt4Var.invoke(obj, buaVar);
            smd.a(xx2Var, c);
            if (invoke == gy2.a) {
                kx2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            smd.a(xx2Var, c);
            throw th;
        }
    }
}
