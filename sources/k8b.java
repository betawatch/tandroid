// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k8b extends pt4 {
    public final /* synthetic */ f7a b;
    public final /* synthetic */ ti2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8b(ti2 ti2Var, f7a f7aVar, f7a f7aVar2) {
        super(f7aVar);
        this.c = ti2Var;
        this.b = f7aVar2;
    }

    @Override // pt4, f7a
    public final e7a f(long j) {
        e7a f = this.b.f(j);
        h7a h7aVar = f.a;
        long j2 = h7aVar.a;
        long j3 = h7aVar.b;
        long j4 = this.c.b;
        h7a h7aVar2 = new h7a(j2, j3 + j4);
        h7a h7aVar3 = f.b;
        return new e7a(h7aVar2, new h7a(h7aVar3.a, h7aVar3.b + j4));
    }
}
