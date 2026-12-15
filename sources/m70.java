// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class m70 implements cz7 {
    public static final m70 a = new m70();
    public static final pe4 b = pe4.c("baseAddress");
    public static final pe4 c = pe4.c("size");
    public static final pe4 d = pe4.c("name");
    public static final pe4 e = pe4.c("uuid");

    @Override // j64
    public final void a(Object obj, Object obj2) {
        b23 b23Var = (b23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.g(b, ((ga0) b23Var).a);
        ga0 ga0Var = (ga0) b23Var;
        dz7Var.g(c, ga0Var.b);
        dz7Var.a(d, ga0Var.c);
        String str = ga0Var.d;
        dz7Var.a(e, str != null ? str.getBytes(s23.a) : null);
    }
}
