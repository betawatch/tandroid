// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class l8b extends es4 {
    public final /* synthetic */ q6a b;
    public final /* synthetic */ xi2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8b(xi2 xi2Var, q6a q6aVar, q6a q6aVar2) {
        super(q6aVar);
        this.c = xi2Var;
        this.b = q6aVar2;
    }

    @Override // es4, q6a
    public final p6a f(long j) {
        p6a f = this.b.f(j);
        s6a s6aVar = f.a;
        long j2 = s6aVar.a;
        long j3 = s6aVar.b;
        long j4 = this.c.b;
        s6a s6aVar2 = new s6a(j2, j3 + j4);
        s6a s6aVar3 = f.b;
        return new p6a(s6aVar2, new s6a(s6aVar3.a, s6aVar3.b + j4));
    }
}
