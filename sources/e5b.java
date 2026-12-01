// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class e5b extends vq4 {
    public final /* synthetic */ u3a b;
    public final /* synthetic */ bi2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5b(bi2 bi2Var, u3a u3aVar, u3a u3aVar2) {
        super(u3aVar);
        this.c = bi2Var;
        this.b = u3aVar2;
    }

    @Override // vq4, u3a
    public final t3a e(long j) {
        t3a e = this.b.e(j);
        w3a w3aVar = e.a;
        long j2 = w3aVar.a;
        long j3 = w3aVar.b;
        long j4 = this.c.b;
        w3a w3aVar2 = new w3a(j2, j3 + j4);
        w3a w3aVar3 = e.b;
        return new t3a(w3aVar2, new w3a(w3aVar3.a, w3aVar3.b + j4));
    }
}
