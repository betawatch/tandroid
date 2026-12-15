// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class usd {
    public static final vk9 a = new vk9("NO_THREAD_ELEMENTS", (byte) 1);
    public static final jp2 b = new jp2(6);
    public static final jp2 c = new jp2(7);
    public static final jp2 d = new jp2(8);

    public static final void a(d03 d03Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof f1c)) {
                d03Var.fold(null, c).getClass();
                gfc.e();
                return;
            }
            zz2[] zz2VarArr = ((f1c) obj).b;
            int length = zz2VarArr.length - 1;
            if (length < 0) {
                return;
            }
            zz2 zz2Var = zz2VarArr[length];
            throw null;
        }
    }

    public static final Object b(d03 d03Var) {
        Object fold = d03Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(d03 d03Var, Object obj) {
        if (obj == null) {
            obj = b(d03Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return d03Var.fold(new f1c(((Number) obj).intValue(), d03Var), d);
        }
        gfc.e();
        return null;
    }
}
