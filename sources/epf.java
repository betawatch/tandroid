// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class epf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hpf b;

    public /* synthetic */ epf(hpf hpfVar, byte b) {
        this.a = b;
        this.b = hpfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hpf hpfVar = this.b;
        switch (b) {
            case 0:
                hpfVar.i();
                break;
            default:
                Runnable runnable = hpfVar.g0;
                hpfVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
