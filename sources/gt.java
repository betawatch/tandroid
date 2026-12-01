// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                us8 us8Var = (us8) obj;
                mpc mpcVar = us8Var.c;
                int i = mpcVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        mpcVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    mpcVar.c(i - 1, true);
                }
                us8Var.b = false;
                break;
            case 4:
                xv9 xv9Var = ((mv9) obj).a;
                if (xv9Var.t0 != f) {
                    xv9Var.t0 = f;
                    xv9Var.r();
                    xv9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                lw9 lw9Var = (lw9) obj;
                lw9Var.i = f;
                z74 z74Var = lw9Var.f;
                if (z74Var != null) {
                    z74Var.R(f);
                    break;
                }
                break;
        }
    }
}
