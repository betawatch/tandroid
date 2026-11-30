// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ct implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ hq7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ct(hq7 hq7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) hq7Var;
                jw5 jw5Var = (jw5) obj;
                oVar.i0.N.c(true, 0.0f);
                jw5Var.p = new ht(oVar, f, (byte) 0);
                jw5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) hq7Var;
                a77 a77Var = (a77) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(a77Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
