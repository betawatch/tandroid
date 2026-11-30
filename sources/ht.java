// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ht(Object obj, float f, byte b) {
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
                m11 m11Var = (m11) obj;
                if (m11Var.a.getTranslationX() == f) {
                    m11Var.E.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                iq8 iq8Var = (iq8) obj;
                ymc ymcVar = iq8Var.c;
                int i = ymcVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        ymcVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    ymcVar.c(i - 1, true);
                }
                iq8Var.b = false;
                break;
            case 4:
                ot9 ot9Var = ((dt9) obj).a;
                if (ot9Var.t0 != f) {
                    ot9Var.t0 = f;
                    ot9Var.r();
                    ot9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                au9 au9Var = (au9) obj;
                au9Var.i = f;
                b74 b74Var = au9Var.f;
                if (b74Var != null) {
                    b74Var.R(f);
                    break;
                }
                break;
        }
    }
}
