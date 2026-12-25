// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ r28 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ev(r28 r28Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = r28Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) r28Var;
                d76 d76Var = (d76) obj;
                oVar.l0.Q.c(true, 0.0f);
                d76Var.p = new iv(oVar, f, (byte) 0);
                d76Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) r28Var;
                qh7 qh7Var = (qh7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(qh7Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    break;
                }
                break;
        }
    }
}
