// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class arg {
    public static final za4 a = new za4("NO_THREAD_ELEMENTS", (byte) 2);
    public static final km2 b = new km2(6);
    public static final km2 c = new km2(7);
    public static final km2 d = new km2(8);

    public static final void a(uw2 uw2Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof eye)) {
                uw2Var.fold(null, c).getClass();
                o7f.e();
                return;
            }
            qw2[] qw2VarArr = ((eye) obj).b;
            int length = qw2VarArr.length - 1;
            if (length < 0) {
                return;
            }
            qw2 qw2Var = qw2VarArr[length];
            throw null;
        }
    }

    public static final Object b(uw2 uw2Var) {
        Object fold = uw2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(uw2 uw2Var, Object obj) {
        if (obj == null) {
            obj = b(uw2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return uw2Var.fold(new eye(((Number) obj).intValue(), uw2Var), d);
        }
        o7f.e();
        return null;
    }
}
