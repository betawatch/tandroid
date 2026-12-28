// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h90 implements mz7 {
    public static final h90 a = new h90();
    public static final kf4 b = new kf4("eventsDroppedCount", h50.o(h50.n(e59.class, new hz(1))));
    public static final kf4 c = new kf4("reason", h50.o(h50.n(e59.class, new hz(3))));

    @Override // r64
    public final void a(Object obj, Object obj2) {
        zk6 zk6Var = (zk6) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, zk6Var.a);
        nz7Var.a(c, zk6Var.b);
    }
}
