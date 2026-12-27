// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class swa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uwa b;

    public /* synthetic */ swa(uwa uwaVar, byte b) {
        this.a = b;
        this.b = uwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        uwa uwaVar = this.b;
        switch (b) {
            case 0:
                uwaVar.post(new swa(uwaVar, b2));
                break;
            default:
                uwaVar.f0.N0 = true;
                uwaVar.L.clear();
                uwaVar.M.clear();
                uwaVar.N.clear();
                uwaVar.invalidate();
                break;
        }
    }
}
