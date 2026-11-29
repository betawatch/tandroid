// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b6c implements b16, a16 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ kfc c;

    public /* synthetic */ b6c(kfc kfcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = kfcVar;
    }

    @Override // b16
    public final void a(String str) {
        s6c.E0(this.a, str, this.b, this.c);
    }

    @Override // a16
    public final void n(Exception exc) {
        s6c.E0(this.a, "en", this.b, this.c);
    }
}
