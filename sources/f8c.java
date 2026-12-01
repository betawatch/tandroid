// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f8c implements g26, f26 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ohc c;

    public /* synthetic */ f8c(ohc ohcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = ohcVar;
    }

    @Override // g26
    public final void a(String str) {
        w8c.y0(this.a, str, this.b, this.c);
    }

    @Override // f26
    public final void l(Exception exc) {
        w8c.y0(this.a, "en", this.b, this.c);
    }
}
