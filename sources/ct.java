// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ct implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ap7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ct(ap7 ap7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = ap7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) ap7Var;
                gv5 gv5Var = (gv5) obj;
                oVar.i0.N.c(true, 0.0f);
                gv5Var.p = new ht(oVar, f, (byte) 0);
                gv5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) ap7Var;
                y57 y57Var = (y57) obj;
                String[] strArr = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(y57Var)) {
                        mediaController.l0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
