// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ kv7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu(kv7 kv7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) kv7Var;
                q06 q06Var = (q06) obj;
                oVar.i0.N.c(true, 0.0f);
                q06Var.p = new gu(oVar, f, (byte) 0);
                q06Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) kv7Var;
                xa7 xa7Var = (xa7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(xa7Var)) {
                        mediaController.f0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
