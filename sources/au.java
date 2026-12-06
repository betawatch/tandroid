// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class au implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ au(Object obj, float f, byte b) {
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
                p21 p21Var = (p21) obj;
                if (p21Var.a.getTranslationX() == f) {
                    p21Var.E.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                zu8 zu8Var = (zu8) obj;
                gsc gscVar = zu8Var.c;
                int i = gscVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        gscVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    gscVar.c(i - 1, true);
                }
                zu8Var.b = false;
                break;
            case 4:
                hy9 hy9Var = ((wx9) obj).a;
                if (hy9Var.t0 != f) {
                    hy9Var.t0 = f;
                    hy9Var.r();
                    hy9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                uy9 uy9Var = (uy9) obj;
                uy9Var.i = f;
                x84 x84Var = uy9Var.f;
                if (x84Var != null) {
                    x84Var.R(f);
                    break;
                }
                break;
        }
    }
}
