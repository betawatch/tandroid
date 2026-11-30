// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ruc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uuc b;

    public /* synthetic */ ruc(uuc uucVar, byte b) {
        this.a = b;
        this.b = uucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uuc uucVar = this.b;
        switch (b) {
            case 0:
                uucVar.i();
                break;
            default:
                Runnable runnable = uucVar.d0;
                uucVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
