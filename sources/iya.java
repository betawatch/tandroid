// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iya implements kfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ kfc c;
    public final /* synthetic */ rfc d;

    public /* synthetic */ iya(rfc rfcVar, boolean[] zArr, kfc kfcVar) {
        this.d = rfcVar;
        this.b = zArr;
        this.c = kfcVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rfc rfcVar = this.d;
        kfc kfcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                kfcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                kfcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (rfcVar != null) {
                    rfcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ iya(boolean[] zArr, kfc kfcVar, rfc rfcVar) {
        this.b = zArr;
        this.c = kfcVar;
        this.d = rfcVar;
    }
}
