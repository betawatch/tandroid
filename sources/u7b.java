// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u7b extends as4 {
    public final /* synthetic */ c6a b;
    public final /* synthetic */ ti2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7b(ti2 ti2Var, c6a c6aVar, c6a c6aVar2) {
        super(c6aVar);
        this.c = ti2Var;
        this.b = c6aVar2;
    }

    @Override // as4, c6a
    public final b6a f(long j) {
        b6a f = this.b.f(j);
        e6a e6aVar = f.a;
        long j2 = e6aVar.a;
        long j3 = e6aVar.b;
        long j4 = this.c.b;
        e6a e6aVar2 = new e6a(j2, j3 + j4);
        e6a e6aVar3 = f.b;
        return new b6a(e6aVar2, new e6a(e6aVar3.a, e6aVar3.b + j4));
    }
}
