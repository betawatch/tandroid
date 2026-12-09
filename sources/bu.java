// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ zu7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bu(zu7 zu7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) zu7Var;
                wz5 wz5Var = (wz5) obj;
                oVar.i0.N.c(true, 0.0f);
                wz5Var.p = new fu(oVar, f, (byte) 0);
                wz5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) zu7Var;
                pa7 pa7Var = (pa7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(pa7Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
