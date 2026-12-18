// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                ((o) obj).l0.Q.c(true, f);
                break;
            case 1:
                m31 m31Var = (m31) obj;
                if (m31Var.a.getTranslationX() == f) {
                    m31Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((uv7) ((hn4) obj).b).d.k(f);
                break;
            case 4:
                t39 t39Var = (t39) obj;
                c5d c5dVar = t39Var.c;
                int i = c5dVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        c5dVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    c5dVar.c(i - 1, true);
                }
                t39Var.b = false;
                break;
            case 5:
                r7a r7aVar = ((g7a) obj).a;
                if (r7aVar.w0 != f) {
                    r7aVar.w0 = f;
                    r7aVar.r();
                    r7aVar.f.requestLayout();
                    break;
                }
                break;
            case 6:
                d8a d8aVar = (d8a) obj;
                d8aVar.i = f;
                vc4 vc4Var = d8aVar.f;
                if (vc4Var != null) {
                    vc4Var.R(f);
                    break;
                }
                break;
            default:
                ((v3b) ((mk2) obj).c).d.k(f);
                break;
        }
    }
}
