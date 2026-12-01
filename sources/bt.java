// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ jr7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bt(jr7 jr7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = jr7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) jr7Var;
                ix5 ix5Var = (ix5) obj;
                oVar.i0.N.c(true, 0.0f);
                ix5Var.p = new gt(oVar, f, (byte) 0);
                ix5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) jr7Var;
                a87 a87Var = (a87) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(a87Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
