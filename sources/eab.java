// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class eab extends us4 {
    public final /* synthetic */ a8a b;
    public final /* synthetic */ jj2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eab(jj2 jj2Var, a8a a8aVar, a8a a8aVar2) {
        super(a8aVar);
        this.c = jj2Var;
        this.b = a8aVar2;
    }

    @Override // us4, a8a
    public final z7a f(long j) {
        z7a f = this.b.f(j);
        c8a c8aVar = f.a;
        long j2 = c8aVar.a;
        long j3 = c8aVar.b;
        long j4 = this.c.b;
        c8a c8aVar2 = new c8a(j2, j3 + j4);
        c8a c8aVar3 = f.b;
        return new z7a(c8aVar2, new c8a(c8aVar3.a, c8aVar3.b + j4));
    }
}
