// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
