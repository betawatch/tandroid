// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ tw7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu(tw7 tw7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) tw7Var;
                g16 g16Var = (g16) obj;
                oVar.i0.N.c(true, 0.0f);
                g16Var.p = new gu(oVar, f, (byte) 0);
                g16Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) tw7Var;
                fc7 fc7Var = (fc7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(fc7Var)) {
                        mediaController.f0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
