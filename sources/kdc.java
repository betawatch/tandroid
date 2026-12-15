// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kdc implements u56, t56 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ vmc c;

    public /* synthetic */ kdc(vmc vmcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = vmcVar;
    }

    @Override // u56
    public final void a(String str) {
        bec.y0(this.a, str, this.b, this.c);
    }

    @Override // t56
    public final void k(Exception exc) {
        bec.y0(this.a, "en", this.b, this.c);
    }
}
