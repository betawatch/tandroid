// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef implements fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ef(byte b, rfc rfcVar, boolean[] zArr) {
        this.a = b;
        this.b = rfcVar;
        this.c = zArr;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                rfcVar.a(Boolean.TRUE);
                zArr[0] = true;
                ieVar.dismiss();
                break;
        }
    }
}
