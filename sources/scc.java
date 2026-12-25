// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class scc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ adc b;

    public /* synthetic */ scc(adc adcVar, byte b) {
        this.a = b;
        this.b = adcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        adc adcVar = this.b;
        switch (b) {
            case 0:
                adcVar.b(false);
                break;
            case 1:
                adcVar.c();
                break;
            default:
                adcVar.b(false);
                break;
        }
    }
}
