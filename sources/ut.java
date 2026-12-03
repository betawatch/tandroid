// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ut(Object obj, float f, byte b) {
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
                j21 j21Var = (j21) obj;
                if (j21Var.a.getTranslationX() == f) {
                    j21Var.E.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                jt8 jt8Var = (jt8) obj;
                jqc jqcVar = jt8Var.c;
                int i = jqcVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        jqcVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    jqcVar.c(i - 1, true);
                }
                jt8Var.b = false;
                break;
            case 4:
                nw9 nw9Var = ((cw9) obj).a;
                if (nw9Var.t0 != f) {
                    nw9Var.t0 = f;
                    nw9Var.r();
                    nw9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                ax9 ax9Var = (ax9) obj;
                ax9Var.i = f;
                t84 t84Var = ax9Var.f;
                if (t84Var != null) {
                    t84Var.R(f);
                    break;
                }
                break;
        }
    }
}
