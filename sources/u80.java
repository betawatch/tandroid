// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class u80 implements cz7 {
    public static final u80 a = new u80();
    public static final pe4 b = new pe4("currentCacheSizeBytes", o40.o(o40.n(p59.class, new ty(1))));
    public static final pe4 c = new pe4("maxCacheSizeBytes", o40.o(o40.n(p59.class, new ty(2))));

    @Override // j64
    public final void a(Object obj, Object obj2) {
        xeb xebVar = (xeb) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.g(b, xebVar.a);
        dz7Var.g(c, xebVar.b);
    }
}
