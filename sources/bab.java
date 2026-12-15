// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bab extends ts4 {
    public final /* synthetic */ x7a b;
    public final /* synthetic */ jj2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bab(jj2 jj2Var, x7a x7aVar, x7a x7aVar2) {
        super(x7aVar);
        this.c = jj2Var;
        this.b = x7aVar2;
    }

    @Override // ts4, x7a
    public final w7a f(long j) {
        w7a f = this.b.f(j);
        z7a z7aVar = f.a;
        long j2 = z7aVar.a;
        long j3 = z7aVar.b;
        long j4 = this.c.b;
        z7a z7aVar2 = new z7a(j2, j3 + j4);
        z7a z7aVar3 = f.b;
        return new w7a(z7aVar2, new z7a(z7aVar3.a, z7aVar3.b + j4));
    }
}
