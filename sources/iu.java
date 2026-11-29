// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iu(Object obj, float f, byte b) {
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
                l21 l21Var = (l21) obj;
                if (l21Var.a.getTranslationX() == f) {
                    l21Var.E.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                pq8 pq8Var = (pq8) obj;
                jnc jncVar = pq8Var.c;
                int i = jncVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        jncVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    jncVar.c(i - 1, true);
                }
                pq8Var.b = false;
                break;
            case 4:
                wt9 wt9Var = ((lt9) obj).a;
                if (wt9Var.t0 != f) {
                    wt9Var.t0 = f;
                    wt9Var.r();
                    wt9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                ku9 ku9Var = (ku9) obj;
                ku9Var.i = f;
                v74 v74Var = ku9Var.f;
                if (v74Var != null) {
                    v74Var.R(f);
                    break;
                }
                break;
        }
    }
}
