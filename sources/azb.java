// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class azb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ izb b;

    public /* synthetic */ azb(izb izbVar, byte b) {
        this.a = b;
        this.b = izbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        izb izbVar = this.b;
        switch (b) {
            case 0:
                izbVar.b(false);
                break;
            case 1:
                izbVar.c();
                break;
            default:
                izbVar.b(false);
                break;
        }
    }
}
