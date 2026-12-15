// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class u80 implements iz7 {
    public static final u80 a = new u80();
    public static final se4 b = new se4("currentCacheSizeBytes", o40.o(o40.n(v59.class, new ty(1))));
    public static final se4 c = new se4("maxCacheSizeBytes", o40.o(o40.n(v59.class, new ty(2))));

    @Override // m64
    public final void a(Object obj, Object obj2) {
        efb efbVar = (efb) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.g(b, efbVar.a);
        jz7Var.g(c, efbVar.b);
    }
}
