// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l8b b;

    public /* synthetic */ c8b(l8b l8bVar, byte b) {
        this.a = b;
        this.b = l8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l8b l8bVar = this.b;
        switch (b) {
            case 0:
                ksb ksbVar = l8bVar.T;
                if (ksbVar != null) {
                    l8bVar.T = null;
                    l8bVar.removeView(ksbVar);
                    break;
                }
                break;
            default:
                j8b j8bVar = l8bVar.a0;
                if (j8bVar != null) {
                    if (j8bVar.r != null) {
                        MediaController.z().d(l8bVar.a0.r);
                        vd4.H(l8bVar.a).b(l8bVar.a0.b, false);
                        l8bVar.a0.getClass();
                    }
                    l8bVar.a0.a();
                    l8bVar.a0 = null;
                }
                l8bVar.e0.a();
                l8bVar.e0 = null;
                break;
        }
    }
}
