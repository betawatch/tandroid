// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class g4e {
    public static final Object a(oz2 oz2Var, Object obj, Object obj2, ov4 ov4Var, bz2 bz2Var) {
        Object c = qqd.c(oz2Var, obj2);
        try {
            vxa vxaVar = new vxa(bz2Var, oz2Var);
            nfc.a(2, ov4Var);
            Object invoke = ov4Var.invoke(obj, vxaVar);
            qqd.a(oz2Var, c);
            if (invoke == xz2.a) {
                bz2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            qqd.a(oz2Var, c);
            throw th;
        }
    }
}
