// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;

    public /* synthetic */ lya(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.V1();
                break;
            case 1:
                p0bVar.onBackPressed();
                break;
            default:
                new qh5(p0bVar.getContext()).show();
                break;
        }
    }
}
