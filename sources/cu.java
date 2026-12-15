// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ qv7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu(qv7 qv7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) qv7Var;
                v06 v06Var = (v06) obj;
                oVar.i0.N.c(true, 0.0f);
                v06Var.p = new gu(oVar, f, (byte) 0);
                v06Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) qv7Var;
                db7 db7Var = (db7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(db7Var)) {
                        mediaController.f0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
