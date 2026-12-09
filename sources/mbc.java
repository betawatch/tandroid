// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mbc implements w46, v46 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zkc c;

    public /* synthetic */ mbc(zkc zkcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = zkcVar;
    }

    @Override // w46
    public final void a(String str) {
        dcc.y0(this.a, str, this.b, this.c);
    }

    @Override // v46
    public final void l(Exception exc) {
        dcc.y0(this.a, "en", this.b, this.c);
    }
}
