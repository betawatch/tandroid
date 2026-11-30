// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ewc b;

    public /* synthetic */ bwc(ewc ewcVar, byte b) {
        this.a = b;
        this.b = ewcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ewc ewcVar = this.b;
        switch (b) {
            case 0:
                ewcVar.i();
                break;
            default:
                Runnable runnable = ewcVar.d0;
                ewcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
