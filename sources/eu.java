// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ r18 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eu(r18 r18Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = r18Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) r18Var;
                y56 y56Var = (y56) obj;
                oVar.l0.Q.c(true, 0.0f);
                y56Var.p = new iu(oVar, f, (byte) 0);
                y56Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) r18Var;
                ug7 ug7Var = (ug7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(ug7Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    break;
                }
                break;
        }
    }
}
