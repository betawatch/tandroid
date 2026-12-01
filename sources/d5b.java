// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d5b extends wq4 {
    public final /* synthetic */ t3a b;
    public final /* synthetic */ bi2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5b(bi2 bi2Var, t3a t3aVar, t3a t3aVar2) {
        super(t3aVar);
        this.c = bi2Var;
        this.b = t3aVar2;
    }

    @Override // wq4, t3a
    public final s3a e(long j) {
        s3a e = this.b.e(j);
        v3a v3aVar = e.a;
        long j2 = v3aVar.a;
        long j3 = v3aVar.b;
        long j4 = this.c.b;
        v3a v3aVar2 = new v3a(j2, j3 + j4);
        v3a v3aVar3 = e.b;
        return new s3a(v3aVar2, new v3a(v3aVar3.a, v3aVar3.b + j4));
    }
}
