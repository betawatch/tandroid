// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gdc implements r56, q56 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ qmc c;

    public /* synthetic */ gdc(qmc qmcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = qmcVar;
    }

    @Override // r56
    public final void a(String str) {
        xdc.y0(this.a, str, this.b, this.c);
    }

    @Override // q56
    public final void k(Exception exc) {
        xdc.y0(this.a, "en", this.b, this.c);
    }
}
