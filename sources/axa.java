// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class axa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxa b;

    public /* synthetic */ axa(cxa cxaVar, byte b) {
        this.a = b;
        this.b = cxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        cxa cxaVar = this.b;
        switch (b) {
            case 0:
                cxaVar.post(new axa(cxaVar, b2));
                break;
            default:
                cxaVar.f0.N0 = true;
                cxaVar.L.clear();
                cxaVar.M.clear();
                cxaVar.N.clear();
                cxaVar.invalidate();
                break;
        }
    }
}
