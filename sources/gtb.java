// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gtb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gtb(uub uubVar, boolean z, byte b) {
        this.a = b;
        this.b = uubVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.V = null;
                uubVar.e = false;
                uubVar.p(z);
                break;
            case 1:
                uubVar.d(z);
                break;
            default:
                if (!z) {
                    uubVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
