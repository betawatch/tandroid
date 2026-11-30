// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class smd {
    public static final sy5 a = new sy5("NO_THREAD_ELEMENTS", (byte) 1);
    public static final hn2 b = new hn2(6);
    public static final hn2 c = new hn2(7);
    public static final hn2 d = new hn2(8);

    public static final void a(xx2 xx2Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof cvb)) {
                xx2Var.fold(null, c).getClass();
                fhc.d();
                return;
            }
            tx2[] tx2VarArr = ((cvb) obj).b;
            int length = tx2VarArr.length - 1;
            if (length < 0) {
                return;
            }
            tx2 tx2Var = tx2VarArr[length];
            throw null;
        }
    }

    public static final Object b(xx2 xx2Var) {
        Object fold = xx2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(xx2 xx2Var, Object obj) {
        if (obj == null) {
            obj = b(xx2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return xx2Var.fold(new cvb(((Number) obj).intValue(), xx2Var), d);
        }
        fhc.d();
        return null;
    }
}
