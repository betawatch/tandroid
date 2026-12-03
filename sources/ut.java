// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                kt8 kt8Var = (kt8) obj;
                kqc kqcVar = kt8Var.c;
                int i = kqcVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        kqcVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    kqcVar.c(i - 1, true);
                }
                kt8Var.b = false;
                break;
            case 4:
                ow9 ow9Var = ((dw9) obj).a;
                if (ow9Var.t0 != f) {
                    ow9Var.t0 = f;
                    ow9Var.r();
                    ow9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                bx9 bx9Var = (bx9) obj;
                bx9Var.i = f;
                t84 t84Var = bx9Var.f;
                if (t84Var != null) {
                    t84Var.R(f);
                    break;
                }
                break;
        }
    }
}
