// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class deb implements vwc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vwc c;
    public final /* synthetic */ cxc d;

    public /* synthetic */ deb(cxc cxcVar, boolean[] zArr, vwc vwcVar) {
        this.d = cxcVar;
        this.b = zArr;
        this.c = vwcVar;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cxc cxcVar = this.d;
        vwc vwcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (cxcVar != null) {
                    cxcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                vwcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                vwcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (cxcVar != null) {
                    cxcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ deb(boolean[] zArr, vwc vwcVar, cxc cxcVar) {
        this.b = zArr;
        this.c = vwcVar;
        this.d = cxcVar;
    }
}
