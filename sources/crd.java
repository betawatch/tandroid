// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class crd {
    public static final qv2 a = new qv2("NO_THREAD_ELEMENTS", (byte) 3);
    public static final xo2 b = new xo2(6);
    public static final xo2 c = new xo2(7);
    public static final xo2 d = new xo2(8);

    public static final void a(qz2 qz2Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof ozb)) {
                qz2Var.fold(null, c).getClass();
                odc.d();
                return;
            }
            mz2[] mz2VarArr = ((ozb) obj).b;
            int length = mz2VarArr.length - 1;
            if (length < 0) {
                return;
            }
            mz2 mz2Var = mz2VarArr[length];
            throw null;
        }
    }

    public static final Object b(qz2 qz2Var) {
        Object fold = qz2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(qz2 qz2Var, Object obj) {
        if (obj == null) {
            obj = b(qz2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return qz2Var.fold(new ozb(((Number) obj).intValue(), qz2Var), d);
        }
        odc.d();
        return null;
    }
}
