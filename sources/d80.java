// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class d80 implements hv7 {
    public static final d80 a = new d80();
    public static final pc4 b = pc4.c("processName");
    public static final pc4 c = pc4.c("pid");
    public static final pc4 d = pc4.c("importance");
    public static final pc4 e = pc4.c("defaultProcess");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        ft8 ft8Var = (ft8) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, ft8Var.a);
        iv7Var.e(c, ft8Var.b);
        iv7Var.e(d, ft8Var.c);
        iv7Var.d(e, ft8Var.d);
    }
}
