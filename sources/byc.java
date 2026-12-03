// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class byc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyc b;

    public /* synthetic */ byc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                fycVar.i();
                break;
            default:
                Runnable runnable = fycVar.d0;
                fycVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
