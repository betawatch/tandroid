// default package

import org.telegram.ui.l;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tu(Object obj, float f, byte b) {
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
                t21 t21Var = (t21) obj;
                if (t21Var.a.getTranslationX() == f) {
                    t21Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((xm7) ((ej4) obj).b).d.k(f);
                break;
            case 4:
                ft8 ft8Var = (ft8) obj;
                itf itfVar = ft8Var.c;
                int i = itfVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        itfVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    itfVar.c(i - 1, true);
                }
                ft8Var.b = false;
                break;
            case 5:
                ev9 ev9Var = ((xu9) obj).a;
                if (ev9Var.w0 != f) {
                    ev9Var.w0 = f;
                    ev9Var.r();
                    ev9Var.f.requestLayout();
                    break;
                }
                break;
            case 6:
                qv9 qv9Var = (qv9) obj;
                qv9Var.i = f;
                e84 e84Var = qv9Var.f;
                if (e84Var != null) {
                    e84Var.R(f);
                    break;
                }
                break;
            default:
                ((mpa) ((hh2) obj).c).d.k(f);
                break;
        }
    }
}
