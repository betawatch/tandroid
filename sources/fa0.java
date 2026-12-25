// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fa0 implements k68 {
    public static final fa0 a = new fa0();
    public static final hj4 b = new hj4("currentCacheSizeBytes", y50.o(y50.n(fd9.class, new yz(1))));
    public static final hj4 c = new hj4("maxCacheSizeBytes", y50.o(y50.n(fd9.class, new yz(2))));

    @Override // la4
    public final void a(Object obj, Object obj2) {
        unb unbVar = (unb) obj;
        l68 l68Var = (l68) obj2;
        l68Var.g(b, unbVar.a);
        l68Var.g(c, unbVar.b);
    }
}
