// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gt(Object obj, float f, byte b) {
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
                x11 x11Var = (x11) obj;
                if (x11Var.a.getTranslationX() == f) {
                    x11Var.E.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                vs8 vs8Var = (vs8) obj;
                ppc ppcVar = vs8Var.c;
                int i = ppcVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        ppcVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    ppcVar.c(i - 1, true);
                }
                vs8Var.b = false;
                break;
            case 4:
                yv9 yv9Var = ((nv9) obj).a;
                if (yv9Var.t0 != f) {
                    yv9Var.t0 = f;
                    yv9Var.r();
                    yv9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                mw9 mw9Var = (mw9) obj;
                mw9Var.i = f;
                y74 y74Var = mw9Var.f;
                if (y74Var != null) {
                    y74Var.R(f);
                    break;
                }
                break;
        }
    }
}
