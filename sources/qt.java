// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ as7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qt(as7 as7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = as7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) as7Var;
                dy5 dy5Var = (dy5) obj;
                oVar.i0.N.c(true, 0.0f);
                dy5Var.p = new vt(oVar, f, (byte) 0);
                dy5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) as7Var;
                u87 u87Var = (u87) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(u87Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
