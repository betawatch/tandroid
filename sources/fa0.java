// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fa0 implements y68 {
    public static final fa0 a = new fa0();
    public static final jj4 b = new jj4("currentCacheSizeBytes", y50.o(y50.n(fe9.class, new yz(1))));
    public static final jj4 c = new jj4("maxCacheSizeBytes", y50.o(y50.n(fe9.class, new yz(2))));

    @Override // na4
    public final void a(Object obj, Object obj2) {
        tob tobVar = (tob) obj;
        z68 z68Var = (z68) obj2;
        z68Var.g(b, tobVar.a);
        z68Var.g(c, tobVar.b);
    }
}
