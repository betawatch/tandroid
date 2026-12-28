// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n90 implements mz7 {
    public static final n90 a = new n90();
    public static final kf4 b = new kf4("currentCacheSizeBytes", h50.o(h50.n(e59.class, new hz(1))));
    public static final kf4 c = new kf4("maxCacheSizeBytes", h50.o(h50.n(e59.class, new hz(2))));

    @Override // r64
    public final void a(Object obj, Object obj2) {
        ddb ddbVar = (ddb) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, ddbVar.a);
        nz7Var.g(c, ddbVar.b);
    }
}
