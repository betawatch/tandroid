// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i5b implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qmc c;
    public final /* synthetic */ xmc d;

    public /* synthetic */ i5b(xmc xmcVar, boolean[] zArr, qmc qmcVar) {
        this.d = xmcVar;
        this.b = zArr;
        this.c = qmcVar;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xmc xmcVar = this.d;
        qmc qmcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                qmcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                qmcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (xmcVar != null) {
                    xmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ i5b(boolean[] zArr, qmc qmcVar, xmc xmcVar) {
        this.b = zArr;
        this.c = qmcVar;
        this.d = xmcVar;
    }
}
