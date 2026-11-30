// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                qr8 qr8Var = (qr8) obj;
                hoc hocVar = qr8Var.c;
                int i = hocVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        hocVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    hocVar.c(i - 1, true);
                }
                qr8Var.b = false;
                break;
            case 4:
                vu9 vu9Var = ((ku9) obj).a;
                if (vu9Var.t0 != f) {
                    vu9Var.t0 = f;
                    vu9Var.r();
                    vu9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                jv9 jv9Var = (jv9) obj;
                jv9Var.i = f;
                d74 d74Var = jv9Var.f;
                if (d74Var != null) {
                    d74Var.R(f);
                    break;
                }
                break;
        }
    }
}
