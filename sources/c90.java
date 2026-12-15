// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class c90 implements cz7 {
    public static final c90 a = new c90();
    public static final pe4 b = pe4.c("processName");
    public static final pe4 c = pe4.c("pid");
    public static final pe4 d = pe4.c("importance");
    public static final pe4 e = pe4.c("defaultProcess");

    @Override // j64
    public final void a(Object obj, Object obj2) {
        dx8 dx8Var = (dx8) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, dx8Var.a);
        dz7Var.e(c, dx8Var.b);
        dz7Var.e(d, dx8Var.c);
        dz7Var.d(e, dx8Var.d);
    }
}
