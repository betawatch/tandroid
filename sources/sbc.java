// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class sbc implements l36, k36 {
    public final /* synthetic */ ncc a;
    public final /* synthetic */ e97 b;
    public final /* synthetic */ u21 c;
    public final /* synthetic */ qq2 d;

    public /* synthetic */ sbc(ncc nccVar, e97 e97Var, u21 u21Var, qq2 qq2Var) {
        this.a = nccVar;
        this.b = e97Var;
        this.c = u21Var;
        this.d = qq2Var;
    }

    @Override // l36
    public final void a(String str) {
        pl.e3(new y3b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (Object) this.d, (byte) 9));
    }

    @Override // k36
    public final void l(Exception exc) {
        pl.e3(new qza((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
