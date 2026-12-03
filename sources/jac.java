// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class jac implements a36, z26 {
    public final /* synthetic */ yac a;
    public final /* synthetic */ s87 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ jac(yac yacVar, s87 s87Var, long j, int i) {
        this.a = yacVar;
        this.b = s87Var;
        this.c = j;
        this.d = i;
    }

    @Override // a36
    public final void a(String str) {
        ol.d3(new fac(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // z26
    public final void l(Exception exc) {
        ol.d3(new tb7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
