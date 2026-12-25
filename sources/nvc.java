// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nvc implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svc b;

    public /* synthetic */ nvc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                svcVar.dismiss();
                break;
            default:
                svcVar.h2 = (String) obj;
                l2b l2bVar = svcVar.o2;
                cn.r(l2bVar);
                cn.h3(l2bVar, 350L);
                break;
        }
    }
}
