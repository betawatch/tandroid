// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gu(Object obj, float f, byte b) {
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
                xw8 xw8Var = (xw8) obj;
                quc qucVar = xw8Var.c;
                int i = qucVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        qucVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    qucVar.c(i - 1, true);
                }
                xw8Var.b = false;
                break;
            case 4:
                c0a c0aVar = ((rz9) obj).a;
                if (c0aVar.t0 != f) {
                    c0aVar.t0 = f;
                    c0aVar.r();
                    c0aVar.f.requestLayout();
                    break;
                }
                break;
            default:
                o0a o0aVar = (o0a) obj;
                o0aVar.i = f;
                q94 q94Var = o0aVar.f;
                if (q94Var != null) {
                    q94Var.R(f);
                    break;
                }
                break;
        }
    }
}
