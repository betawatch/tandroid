// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gv(Object obj, float f, byte b) {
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
                g41 g41Var = (g41) obj;
                if (g41Var.a.getTranslationX() == f) {
                    g41Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((bx7) ((kc5) obj).b).d.l(f);
                break;
            case 4:
                b59 b59Var = (b59) obj;
                sqe sqeVar = b59Var.c;
                int i = sqeVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        sqeVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    sqeVar.c(i - 1, true);
                }
                b59Var.b = false;
                break;
            case 5:
                y8a y8aVar = ((n8a) obj).a;
                if (y8aVar.w0 != f) {
                    y8aVar.w0 = f;
                    y8aVar.r();
                    y8aVar.f.requestLayout();
                    break;
                }
                break;
            case 6:
                l9a l9aVar = (l9a) obj;
                l9aVar.i = f;
                td4 td4Var = l9aVar.f;
                if (td4Var != null) {
                    td4Var.R(f);
                    break;
                }
                break;
            default:
                ((k5b) ((gl2) obj).c).d.l(f);
                break;
        }
    }
}
