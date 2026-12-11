// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ nu7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bu(nu7 nu7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) nu7Var;
                uz5 uz5Var = (uz5) obj;
                oVar.i0.N.c(true, 0.0f);
                uz5Var.p = new fu(oVar, f, (byte) 0);
                uz5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) nu7Var;
                ca7 ca7Var = (ca7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.L(ca7Var)) {
                        mediaController.g0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
