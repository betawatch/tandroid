// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ieb implements cxc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zfb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cxc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ cxc f;

    public /* synthetic */ ieb(zfb zfbVar, int i, cxc cxcVar, boolean[] zArr, cxc cxcVar2) {
        this.b = zfbVar;
        this.c = i;
        this.d = cxcVar;
        this.e = zArr;
        this.f = cxcVar2;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        cxc cxcVar = this.f;
        boolean[] zArr = this.e;
        cxc cxcVar2 = this.d;
        int i = this.c;
        zfb zfbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    zfbVar.P();
                }
                if (cxcVar2 != null) {
                    cxcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (cxcVar != null) {
                    cxcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    zfbVar.P();
                }
                if (cxcVar2 != null) {
                    cxcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (cxcVar != null) {
                    cxcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ieb(zfb zfbVar, boolean[] zArr, int i, cxc cxcVar, cxc cxcVar2) {
        this.b = zfbVar;
        this.e = zArr;
        this.c = i;
        this.d = cxcVar;
        this.f = cxcVar2;
    }
}
