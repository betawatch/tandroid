// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ f38 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ev(f38 f38Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = f38Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) f38Var;
                g76 g76Var = (g76) obj;
                oVar.l0.Q.c(true, 0.0f);
                g76Var.p = new iv(oVar, f, (byte) 0);
                g76Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) f38Var;
                fi7 fi7Var = (fi7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(fi7Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    break;
                }
                break;
        }
    }
}
