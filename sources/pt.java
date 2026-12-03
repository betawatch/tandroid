// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ zr7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pt(zr7 zr7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = zr7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) zr7Var;
                by5 by5Var = (by5) obj;
                oVar.i0.N.c(true, 0.0f);
                by5Var.p = new ut(oVar, f, (byte) 0);
                by5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) zr7Var;
                s87 s87Var = (s87) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.J(s87Var)) {
                        mediaController.j0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
