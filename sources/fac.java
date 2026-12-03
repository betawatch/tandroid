// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class fac implements c36, b36 {
    public final /* synthetic */ zac a;
    public final /* synthetic */ u87 b;
    public final /* synthetic */ u21 c;
    public final /* synthetic */ qq2 d;

    public /* synthetic */ fac(zac zacVar, u87 u87Var, u21 u21Var, qq2 qq2Var) {
        this.a = zacVar;
        this.b = u87Var;
        this.c = u21Var;
        this.d = qq2Var;
    }

    @Override // c36
    public final void a(String str) {
        pl.e3(new m2b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override // b36
    public final void l(Exception exc) {
        pl.e3(new aya((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
