// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kub b;

    public /* synthetic */ hl8(kub kubVar, byte b) {
        this.a = b;
        this.b = kubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        kub kubVar = this.b;
        switch (b) {
            case 0:
                kubVar.U();
                break;
            case 1:
                kubVar.g0 = true;
                kubVar.k(true);
                break;
            case 2:
                if (kubVar.J != null) {
                    ztb ztbVar = kubVar.w;
                    if (ztbVar != null) {
                        wt5.c = true;
                        ztbVar.setLayerType(2, null);
                    }
                    kubVar.J.addListener(new ttb(kubVar, b2));
                    kubVar.J.setDuration(320L);
                    kubVar.J.setInterpolator(i83.h);
                    kubVar.J.start();
                    break;
                }
                break;
            case 3:
                kubVar.z0 = null;
                kubVar.U();
                break;
            case 4:
                kubVar.P(true);
                break;
            case 5:
                kubVar.W();
                hub hubVar = kubVar.w0;
                ImageReceiver imageReceiver = hubVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = hubVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    break;
                }
                break;
            default:
                kubVar.i();
                break;
        }
    }
}
