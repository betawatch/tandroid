// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d8c implements h26, g26 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ lhc c;

    public /* synthetic */ d8c(lhc lhcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = lhcVar;
    }

    @Override // h26
    public final void a(String str) {
        u8c.y0(this.a, str, this.b, this.c);
    }

    @Override // g26
    public final void o(Exception exc) {
        u8c.y0(this.a, "en", this.b, this.c);
    }
}
