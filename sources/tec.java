// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tec implements s56, r56 {
    public final /* synthetic */ jfc a;
    public final /* synthetic */ bb7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ tec(jfc jfcVar, bb7 bb7Var, long j, int i) {
        this.a = jfcVar;
        this.b = bb7Var;
        this.c = j;
        this.d = i;
    }

    @Override // s56
    public final void a(String str) {
        bm.f3(new pec(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // r56
    public final void k(Exception exc) {
        bm.f3(new he7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
