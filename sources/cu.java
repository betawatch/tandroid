// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ov7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu(ov7 ov7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = ov7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) ov7Var;
                t06 t06Var = (t06) obj;
                oVar.i0.N.c(true, 0.0f);
                t06Var.p = new gu(oVar, f, (byte) 0);
                t06Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) ov7Var;
                bb7 bb7Var = (bb7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(bb7Var)) {
                        mediaController.f0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
