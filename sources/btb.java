// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class btb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dtb b;
    public final /* synthetic */ ctb c;

    public /* synthetic */ btb(dtb dtbVar, ctb ctbVar, byte b) {
        this.a = b;
        this.b = dtbVar;
        this.c = ctbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ctb ctbVar = this.c;
        dtb dtbVar = this.b;
        switch (b) {
            case 0:
                dtbVar.a(ctbVar);
                break;
            case 1:
                dtbVar.a(ctbVar);
                break;
            default:
                dtbVar.a(ctbVar);
                break;
        }
    }
}
