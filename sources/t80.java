// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class t80 implements sy7 {
    public static final t80 a = new t80();
    public static final ce4 b = new ce4("currentCacheSizeBytes", k10.n(k10.m(y49.class, new ty(1))));
    public static final ce4 c = new ce4("maxCacheSizeBytes", k10.n(k10.m(y49.class, new ty(2))));

    @Override // x54
    public final void a(Object obj, Object obj2) {
        qdb qdbVar = (qdb) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.g(b, qdbVar.a);
        ty7Var.g(c, qdbVar.b);
    }
}
