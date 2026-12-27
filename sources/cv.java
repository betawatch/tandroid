// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ m28 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cv(m28 m28Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = m28Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) m28Var;
                w66 w66Var = (w66) obj;
                oVar.l0.Q.c(true, 0.0f);
                w66Var.p = new gv(oVar, f, (byte) 0);
                w66Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) m28Var;
                hh7 hh7Var = (hh7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(hh7Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    break;
                }
                break;
        }
    }
}
