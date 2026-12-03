// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class kac implements c36, b36 {
    public final /* synthetic */ zac a;
    public final /* synthetic */ u87 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ kac(zac zacVar, u87 u87Var, long j, int i) {
        this.a = zacVar;
        this.b = u87Var;
        this.c = j;
        this.d = i;
    }

    @Override // c36
    public final void a(String str) {
        pl.e3(new gac(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // b36
    public final void l(Exception exc) {
        pl.e3(new ub7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
