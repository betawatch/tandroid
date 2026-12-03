// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class fac implements b36, a36 {
    public final /* synthetic */ zac a;
    public final /* synthetic */ t87 b;
    public final /* synthetic */ t21 c;
    public final /* synthetic */ pq2 d;

    public /* synthetic */ fac(zac zacVar, t87 t87Var, t21 t21Var, pq2 pq2Var) {
        this.a = zacVar;
        this.b = t87Var;
        this.c = t21Var;
        this.d = pq2Var;
    }

    @Override // b36
    public final void a(String str) {
        ol.d3(new m2b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override // a36
    public final void l(Exception exc) {
        ol.d3(new aya((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
