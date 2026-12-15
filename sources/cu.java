// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ nv7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu(nv7 nv7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) nv7Var;
                s06 s06Var = (s06) obj;
                oVar.i0.N.c(true, 0.0f);
                s06Var.p = new gu(oVar, f, (byte) 0);
                s06Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) nv7Var;
                ab7 ab7Var = (ab7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(ab7Var)) {
                        mediaController.f0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
