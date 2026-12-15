// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cab extends us4 {
    public final /* synthetic */ y7a b;
    public final /* synthetic */ jj2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cab(jj2 jj2Var, y7a y7aVar, y7a y7aVar2) {
        super(y7aVar);
        this.c = jj2Var;
        this.b = y7aVar2;
    }

    @Override // us4, y7a
    public final x7a f(long j) {
        x7a f = this.b.f(j);
        a8a a8aVar = f.a;
        long j2 = a8aVar.a;
        long j3 = a8aVar.b;
        long j4 = this.c.b;
        a8a a8aVar2 = new a8a(j2, j3 + j4);
        a8a a8aVar3 = f.b;
        return new x7a(a8aVar2, new a8a(a8aVar3.a, a8aVar3.b + j4));
    }
}
