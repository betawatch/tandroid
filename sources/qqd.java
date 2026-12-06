// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class qqd {
    public static final xu5 a = new xu5("NO_THREAD_ELEMENTS");
    public static final so2 b = new so2(6);
    public static final so2 c = new so2(7);
    public static final so2 d = new so2(8);

    public static final void a(oz2 oz2Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof zyb)) {
                oz2Var.fold(null, c).getClass();
                lec.d();
                return;
            }
            kz2[] kz2VarArr = ((zyb) obj).b;
            int length = kz2VarArr.length - 1;
            if (length < 0) {
                return;
            }
            kz2 kz2Var = kz2VarArr[length];
            throw null;
        }
    }

    public static final Object b(oz2 oz2Var) {
        Object fold = oz2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(oz2 oz2Var, Object obj) {
        if (obj == null) {
            obj = b(oz2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return oz2Var.fold(new zyb(((Number) obj).intValue(), oz2Var), d);
        }
        lec.d();
        return null;
    }
}
