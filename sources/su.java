// default package

import org.telegram.ui.l;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ su(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((l) obj).l0.Q.c(true, f);
                break;
            case 1:
                e31 e31Var = (e31) obj;
                if (e31Var.a.getTranslationX() == f) {
                    e31Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((xp7) ((mk4) obj).a).d.k(f);
                break;
            case 4:
                ow8 ow8Var = (ow8) obj;
                hhf hhfVar = ow8Var.c;
                int i = hhfVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        hhfVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    hhfVar.c(i - 1, true);
                }
                ow8Var.b = false;
                break;
            case 5:
                kz9 kz9Var = ((cz9) obj).a;
                if (kz9Var.w0 != f) {
                    kz9Var.w0 = f;
                    kz9Var.r();
                    kz9Var.f.requestLayout();
                    break;
                }
                break;
            case 6:
                wz9 wz9Var = (wz9) obj;
                wz9Var.i = f;
                ea4 ea4Var = wz9Var.f;
                if (ea4Var != null) {
                    ea4Var.R(f);
                    break;
                }
                break;
            default:
                ((jua) ((ti2) obj).c).d.k(f);
                break;
        }
    }
}
