// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class q50 implements us7 {
    public static final q50 a = new q50();
    public static final ob4 b = ob4.c("arch");
    public static final ob4 c = ob4.c("libraryName");
    public static final ob4 d = ob4.c("buildId");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        kz2 kz2Var = (kz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((g80) kz2Var).a);
        g80 g80Var = (g80) kz2Var;
        vs7Var.a(c, g80Var.b);
        vs7Var.a(d, g80Var.c);
    }
}
