// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q8b extends gs4 {
    public final /* synthetic */ w6a b;
    public final /* synthetic */ xi2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8b(xi2 xi2Var, w6a w6aVar, w6a w6aVar2) {
        super(w6aVar);
        this.c = xi2Var;
        this.b = w6aVar2;
    }

    @Override // gs4, w6a
    public final v6a f(long j) {
        v6a f = this.b.f(j);
        y6a y6aVar = f.a;
        long j2 = y6aVar.a;
        long j3 = y6aVar.b;
        long j4 = this.c.b;
        y6a y6aVar2 = new y6a(j2, j3 + j4);
        y6a y6aVar3 = f.b;
        return new v6a(y6aVar2, new y6a(y6aVar3.a, y6aVar3.b + j4));
    }
}
