// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class eac implements a36, z26 {
    public final /* synthetic */ yac a;
    public final /* synthetic */ s87 b;
    public final /* synthetic */ t21 c;
    public final /* synthetic */ pq2 d;

    public /* synthetic */ eac(yac yacVar, s87 s87Var, t21 t21Var, pq2 pq2Var) {
        this.a = yacVar;
        this.b = s87Var;
        this.c = t21Var;
        this.d = pq2Var;
    }

    @Override // a36
    public final void a(String str) {
        ol.d3(new l2b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override // z26
    public final void l(Exception exc) {
        ol.d3(new zxa((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
