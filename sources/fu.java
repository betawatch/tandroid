// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fu(Object obj, float f, byte b) {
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
                ((o) obj).i0.N.c(true, f);
                break;
            case 1:
                u21 u21Var = (u21) obj;
                if (u21Var.a.getTranslationX() == f) {
                    u21Var.E.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                vv8 vv8Var = (vv8) obj;
                psc pscVar = vv8Var.c;
                int i = pscVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        pscVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    pscVar.c(i - 1, true);
                }
                vv8Var.b = false;
                break;
            case 4:
                uy9 uy9Var = ((jy9) obj).a;
                if (uy9Var.t0 != f) {
                    uy9Var.t0 = f;
                    uy9Var.r();
                    uy9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                gz9 gz9Var = (gz9) obj;
                gz9Var.i = f;
                a94 a94Var = gz9Var.f;
                if (a94Var != null) {
                    a94Var.R(f);
                    break;
                }
                break;
        }
    }
}
