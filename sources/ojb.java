// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ojb extends ox4 {
    public final /* synthetic */ aha b;
    public final /* synthetic */ gl2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ojb(gl2 gl2Var, aha ahaVar, aha ahaVar2) {
        super(ahaVar);
        this.c = gl2Var;
        this.b = ahaVar2;
    }

    @Override // ox4, aha
    public final zga e(long j) {
        zga e = this.b.e(j);
        cha chaVar = e.a;
        long j2 = chaVar.a;
        long j3 = chaVar.b;
        long j4 = this.c.b;
        cha chaVar2 = new cha(j2, j3 + j4);
        cha chaVar3 = e.b;
        return new zga(chaVar2, new cha(chaVar3.a, chaVar3.b + j4));
    }
}
