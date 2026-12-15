// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5b implements xmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ d7b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xmc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ xmc f;

    public /* synthetic */ n5b(d7b d7bVar, int i, xmc xmcVar, boolean[] zArr, xmc xmcVar2) {
        this.b = d7bVar;
        this.c = i;
        this.d = xmcVar;
        this.e = zArr;
        this.f = xmcVar2;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        xmc xmcVar = this.f;
        boolean[] zArr = this.e;
        xmc xmcVar2 = this.d;
        int i = this.c;
        d7b d7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    d7bVar.P();
                }
                if (xmcVar2 != null) {
                    xmcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (xmcVar != null) {
                    xmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    d7bVar.P();
                }
                if (xmcVar2 != null) {
                    xmcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (xmcVar != null) {
                    xmcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ n5b(d7b d7bVar, boolean[] zArr, int i, xmc xmcVar, xmc xmcVar2) {
        this.b = d7bVar;
        this.e = zArr;
        this.c = i;
        this.d = xmcVar;
        this.f = xmcVar2;
    }
}
