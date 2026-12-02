// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class c80 implements hv7 {
    public static final c80 a = new c80();
    public static final pc4 b = pc4.c("performance");
    public static final pc4 c = pc4.c("crashlytics");
    public static final pc4 d = pc4.c("sessionSamplingRate");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        z73 z73Var = (z73) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, z73Var.a);
        iv7Var.a(c, z73Var.b);
        iv7Var.f(d, z73Var.c);
    }
}
