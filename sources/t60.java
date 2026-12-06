// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class t60 implements nx7 {
    public static final t60 a = new t60();
    public static final yd4 b = yd4.c("arch");
    public static final yd4 c = yd4.c("libraryName");
    public static final yd4 d = yd4.c("buildId");

    @Override // t54
    public final void a(Object obj, Object obj2) {
        c13 c13Var = (c13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ((j90) c13Var).a);
        j90 j90Var = (j90) c13Var;
        ox7Var.a(c, j90Var.b);
        ox7Var.a(d, j90Var.c);
    }
}
