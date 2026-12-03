// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ as7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pt(as7 as7Var, Object obj, float f, byte b) {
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
                cy5 cy5Var = (cy5) obj;
                oVar.i0.N.c(true, 0.0f);
                cy5Var.p = new ut(oVar, f, (byte) 0);
                cy5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) as7Var;
                t87 t87Var = (t87) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.J(t87Var)) {
                        mediaController.j0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
