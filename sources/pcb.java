// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mdb b;

    public /* synthetic */ pcb(mdb mdbVar, byte b) {
        this.a = b;
        this.b = mdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mdb mdbVar = this.b;
        switch (b) {
            case 0:
                mdbVar.s = true;
                mdbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                mdbVar.R = false;
                mdbVar.S = null;
                break;
        }
    }
}
