// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ nt7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qt(nt7 nt7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = nt7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) nt7Var;
                ny5 ny5Var = (ny5) obj;
                oVar.i0.N.c(true, 0.0f);
                ny5Var.p = new vt(oVar, f, (byte) 0);
                ny5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) nt7Var;
                e97 e97Var = (e97) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(e97Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
