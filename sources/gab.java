// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dbb b;

    public /* synthetic */ gab(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                dbbVar.s = true;
                dbbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                dbbVar.R = false;
                dbbVar.S = null;
                break;
        }
    }
}
