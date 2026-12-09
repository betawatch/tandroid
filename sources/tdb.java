// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ reb b;

    public /* synthetic */ tdb(reb rebVar, byte b) {
        this.a = b;
        this.b = rebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        reb rebVar = this.b;
        switch (b) {
            case 0:
                rebVar.s = true;
                rebVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                rebVar.R = false;
                rebVar.S = null;
                break;
        }
    }
}
