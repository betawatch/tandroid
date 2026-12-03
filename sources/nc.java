// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc b;

    public /* synthetic */ nc(oc ocVar, byte b) {
        this.a = b;
        this.b = ocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oc ocVar = this.b;
        switch (b) {
            case 0:
                ocVar.invalidateSelf();
                break;
            case 1:
            default:
                ocVar.a();
                break;
        }
    }
}
