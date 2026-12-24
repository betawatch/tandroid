// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class g6e {
    public static final e36 a = new e36("NO_THREAD_ELEMENTS", (byte) 2);
    public static final qr2 b = new qr2(6);
    public static final qr2 c = new qr2(7);
    public static final qr2 d = new qr2(8);

    public static final void a(k23 k23Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof xbc)) {
                k23Var.fold(null, c).getClass();
                w5c.o();
                return;
            }
            g23[] g23VarArr = ((xbc) obj).b;
            int length = g23VarArr.length - 1;
            if (length < 0) {
                return;
            }
            g23 g23Var = g23VarArr[length];
            throw null;
        }
    }

    public static final Object b(k23 k23Var) {
        Object fold = k23Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(k23 k23Var, Object obj) {
        if (obj == null) {
            obj = b(k23Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return k23Var.fold(new xbc(((Number) obj).intValue(), k23Var), d);
        }
        w5c.o();
        return null;
    }
}
