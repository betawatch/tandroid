// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f3b extends cr4 {
    public final /* synthetic */ a3a b;
    public final /* synthetic */ hh2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3b(hh2 hh2Var, a3a a3aVar, a3a a3aVar2) {
        super(a3aVar);
        this.c = hh2Var;
        this.b = a3aVar2;
    }

    @Override // cr4, a3a
    public final z2a f(long j) {
        z2a f = this.b.f(j);
        c3a c3aVar = f.a;
        long j2 = c3aVar.a;
        long j3 = c3aVar.b;
        long j4 = this.c.b;
        c3a c3aVar2 = new c3a(j2, j3 + j4);
        c3a c3aVar3 = f.b;
        return new z2a(c3aVar2, new c3a(c3aVar3.a, c3aVar3.b + j4));
    }
}
