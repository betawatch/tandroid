// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nya implements rfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ e0b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rfc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ rfc f;

    public /* synthetic */ nya(e0b e0bVar, int i, rfc rfcVar, boolean[] zArr, rfc rfcVar2) {
        this.b = e0bVar;
        this.c = i;
        this.d = rfcVar;
        this.e = zArr;
        this.f = rfcVar2;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        rfc rfcVar = this.f;
        boolean[] zArr = this.e;
        rfc rfcVar2 = this.d;
        int i = this.c;
        e0b e0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    e0bVar.P();
                }
                if (rfcVar2 != null) {
                    rfcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (rfcVar != null) {
                    rfcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    e0bVar.P();
                }
                if (rfcVar2 != null) {
                    rfcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (rfcVar != null) {
                    rfcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nya(e0b e0bVar, boolean[] zArr, int i, rfc rfcVar, rfc rfcVar2) {
        this.b = e0bVar;
        this.e = zArr;
        this.c = i;
        this.d = rfcVar;
        this.f = rfcVar2;
    }
}
