// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
