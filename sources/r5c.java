// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5c implements g06, f06 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zec c;

    public /* synthetic */ r5c(zec zecVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = zecVar;
    }

    @Override // g06
    public final void a(String str) {
        i6c.E0(this.a, str, this.b, this.c);
    }

    @Override // f06
    public final void l(Exception exc) {
        i6c.E0(this.a, "en", this.b, this.c);
    }
}
