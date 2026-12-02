// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ kr7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bt(kr7 kr7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = kr7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) kr7Var;
                hx5 hx5Var = (hx5) obj;
                oVar.i0.N.c(true, 0.0f);
                hx5Var.p = new gt(oVar, f, (byte) 0);
                hx5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) kr7Var;
                z77 z77Var = (z77) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(z77Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
