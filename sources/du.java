// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ kp7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ du(kp7 kp7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = kp7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) kp7Var;
                bw5 bw5Var = (bw5) obj;
                oVar.i0.N.c(true, 0.0f);
                bw5Var.p = new iu(oVar, f, (byte) 0);
                bw5Var.a0();
                break;
            default:
                MediaController mediaController = (MediaController) kp7Var;
                s67 s67Var = (s67) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(s67Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
