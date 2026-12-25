// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ long c;

    public /* synthetic */ rg(cxc cxcVar, long j, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(Long.valueOf(j));
                break;
            default:
                cxcVar.a(Long.valueOf(j));
                break;
        }
    }
}
