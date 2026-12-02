// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class a60 implements hv7 {
    public static final a60 a = new a60();
    public static final pc4 b = pc4.c("arch");
    public static final pc4 c = pc4.c("libraryName");
    public static final pc4 d = pc4.c("buildId");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        e03 e03Var = (e03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, ((q80) e03Var).a);
        q80 q80Var = (q80) e03Var;
        iv7Var.a(c, q80Var.b);
        iv7Var.a(d, q80Var.c);
    }
}
