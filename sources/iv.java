// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iv(Object obj, float f, byte b) {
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
                k41 k41Var = (k41) obj;
                if (k41Var.a.getTranslationX() == f) {
                    k41Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((rw7) ((jo4) obj).b).d.k(f);
                break;
            case 4:
                h49 h49Var = (h49) obj;
                b6d b6dVar = h49Var.c;
                int i = b6dVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        b6dVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    b6dVar.c(i - 1, true);
                }
                h49Var.b = false;
                break;
            case 5:
                f8a f8aVar = ((u7a) obj).a;
                if (f8aVar.w0 != f) {
                    f8aVar.w0 = f;
                    f8aVar.r();
                    f8aVar.f.requestLayout();
                    break;
                }
                break;
            case 6:
                s8a s8aVar = (s8a) obj;
                s8aVar.i = f;
                yd4 yd4Var = s8aVar.f;
                if (yd4Var != null) {
                    yd4Var.R(f);
                    break;
                }
                break;
            default:
                ((s4b) ((nl2) obj).c).d.k(f);
                break;
        }
    }
}
