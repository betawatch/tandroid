// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class kac implements b36, a36 {
    public final /* synthetic */ zac a;
    public final /* synthetic */ t87 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ kac(zac zacVar, t87 t87Var, long j, int i) {
        this.a = zacVar;
        this.b = t87Var;
        this.c = j;
        this.d = i;
    }

    @Override // b36
    public final void a(String str) {
        ol.d3(new gac(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // a36
    public final void l(Exception exc) {
        ol.d3(new ub7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
