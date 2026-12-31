// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class lb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tcb b;

    public /* synthetic */ lb8(tcb tcbVar, byte b) {
        this.a = b;
        this.b = tcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tcb tcbVar = this.b;
        switch (b) {
            case 0:
                tcbVar.dismiss();
                break;
            case 1:
                tcbVar.dismiss();
                break;
            default:
                tcbVar.onBackPressed();
                break;
        }
    }
}
