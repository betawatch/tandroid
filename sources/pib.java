// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pib extends nx4 {
    public final /* synthetic */ bga b;
    public final /* synthetic */ fl2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pib(fl2 fl2Var, bga bgaVar, bga bgaVar2) {
        super(bgaVar);
        this.c = fl2Var;
        this.b = bgaVar2;
    }

    @Override // nx4, bga
    public final aga e(long j) {
        aga e = this.b.e(j);
        dga dgaVar = e.a;
        long j2 = dgaVar.a;
        long j3 = dgaVar.b;
        long j4 = this.c.b;
        dga dgaVar2 = new dga(j2, j3 + j4);
        dga dgaVar3 = e.b;
        return new aga(dgaVar2, new dga(dgaVar3.a, dgaVar3.b + j4));
    }
}
