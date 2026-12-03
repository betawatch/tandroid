// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc b;

    public /* synthetic */ oc(pc pcVar, byte b) {
        this.a = b;
        this.b = pcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pc pcVar = this.b;
        switch (b) {
            case 0:
                pcVar.invalidateSelf();
                break;
            case 1:
            default:
                pcVar.a();
                break;
        }
    }
}
