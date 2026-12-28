// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ uv7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ou(uv7 uv7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = uv7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                l lVar = (l) uv7Var;
                g16 g16Var = (g16) obj;
                lVar.l0.Q.c(true, 0.0f);
                g16Var.p = new su(lVar, f, (byte) 0);
                g16Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) uv7Var;
                xa7 xa7Var = (xa7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(xa7Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    break;
                }
                break;
        }
    }
}
