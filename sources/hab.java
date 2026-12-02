// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebb b;

    public /* synthetic */ hab(ebb ebbVar, byte b) {
        this.a = b;
        this.b = ebbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ebb ebbVar = this.b;
        switch (b) {
            case 0:
                ebbVar.s = true;
                ebbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                ebbVar.R = false;
                ebbVar.S = null;
                break;
        }
    }
}
