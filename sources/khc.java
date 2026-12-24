// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class khc implements g66, f66 {
    public final /* synthetic */ aic a;
    public final /* synthetic */ fc7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ khc(aic aicVar, fc7 fc7Var, long j, int i) {
        this.a = aicVar;
        this.b = fc7Var;
        this.c = j;
        this.d = i;
    }

    @Override // g66
    public final void a(String str) {
        bm.g3(new ghc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // f66
    public final void l(Exception exc) {
        bm.g3(new kf7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
