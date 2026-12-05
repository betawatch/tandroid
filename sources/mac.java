// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mac implements l36, k36 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ yjc c;

    public /* synthetic */ mac(yjc yjcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = yjcVar;
    }

    @Override // l36
    public final void a(String str) {
        dbc.y0(this.a, str, this.b, this.c);
    }

    @Override // k36
    public final void l(Exception exc) {
        dbc.y0(this.a, "en", this.b, this.c);
    }
}
