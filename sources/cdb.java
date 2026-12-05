// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fdb b;

    public /* synthetic */ cdb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                fdbVar.u = false;
                fdbVar.w = true;
                rt7.f(fdbVar.c).k(rt7.C5, fdbVar, Boolean.FALSE);
                break;
            case 1:
                fdbVar.z = false;
                break;
            case 2:
                fdbVar.k.clear();
                fdbVar.d(true);
                break;
            default:
                rt7.f(fdbVar.c).k(rt7.C5, fdbVar);
                break;
        }
    }
}
