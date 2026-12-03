// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6a b;

    public /* synthetic */ m6a(n6a n6aVar, byte b) {
        this.a = b;
        this.b = n6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 0:
                n6aVar.dismiss();
                break;
            default:
                n6aVar.b();
                break;
        }
    }
}
