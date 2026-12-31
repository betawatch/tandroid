// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class cga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dga b;

    public /* synthetic */ cga(dga dgaVar, byte b) {
        this.a = b;
        this.b = dgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dga dgaVar = this.b;
        switch (b) {
            case 0:
                if (dgaVar.x) {
                    dgaVar.d();
                    break;
                }
                break;
            default:
                dgaVar.invalidateSelf();
                break;
        }
    }
}
