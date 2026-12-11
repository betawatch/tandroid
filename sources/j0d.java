// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class j0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0d b;

    public /* synthetic */ j0d(m0d m0dVar, byte b) {
        this.a = b;
        this.b = m0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m0d m0dVar = this.b;
        switch (b) {
            case 0:
                m0dVar.i();
                break;
            default:
                Runnable runnable = m0dVar.d0;
                m0dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
