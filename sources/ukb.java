// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ukb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dlb b;

    public /* synthetic */ ukb(dlb dlbVar, byte b) {
        this.a = b;
        this.b = dlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dlb dlbVar = this.b;
        switch (b) {
            case 0:
                r5c r5cVar = dlbVar.W;
                if (r5cVar != null) {
                    dlbVar.W = null;
                    dlbVar.removeView(r5cVar);
                    break;
                }
                break;
            default:
                blb blbVar = dlbVar.d0;
                if (blbVar != null) {
                    if (blbVar.r != null) {
                        MediaController.x().c(dlbVar.d0.r);
                        kj4.H(dlbVar.a).b(dlbVar.d0.b, false);
                        dlbVar.d0.getClass();
                    }
                    dlbVar.d0.a();
                    dlbVar.d0 = null;
                }
                dlbVar.h0.a();
                dlbVar.h0 = null;
                break;
        }
    }
}
