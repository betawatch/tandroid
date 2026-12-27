// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class bof {
    public static final cy2 a = new cy2("NO_THREAD_ELEMENTS", (byte) 3);
    public static final hr2 b = new hr2((byte) 6);
    public static final hr2 c = new hr2((byte) 7);
    public static final hr2 d = new hr2((byte) 8);

    public static final void a(b23 b23Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof rtd)) {
                b23Var.fold(null, c).getClass();
                mvd.f();
                return;
            }
            x13[] x13VarArr = ((rtd) obj).b;
            int length = x13VarArr.length - 1;
            if (length < 0) {
                return;
            }
            x13 x13Var = x13VarArr[length];
            throw null;
        }
    }

    public static final Object b(b23 b23Var) {
        Object fold = b23Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(b23 b23Var, Object obj) {
        if (obj == null) {
            obj = b(b23Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return b23Var.fold(new rtd(((Number) obj).intValue(), b23Var), d);
        }
        mvd.f();
        return null;
    }
}
