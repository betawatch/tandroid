// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wab b;

    public /* synthetic */ tab(wab wabVar, byte b) {
        this.a = b;
        this.b = wabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wab wabVar = this.b;
        switch (b) {
            case 0:
                wabVar.u = false;
                wabVar.w = true;
                nr7.f(wabVar.c).k(nr7.A5, wabVar, Boolean.FALSE);
                break;
            case 1:
                wabVar.z = false;
                break;
            case 2:
                wabVar.k.clear();
                wabVar.d(true);
                break;
            default:
                nr7.f(wabVar.c).k(nr7.A5, wabVar);
                break;
        }
    }
}
