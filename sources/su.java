// default package

import org.telegram.ui.l;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class su implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ su(Object obj, float f, byte b) {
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
                f31 f31Var = (f31) obj;
                if (f31Var.a.getTranslationX() == f) {
                    f31Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((cr7) ((nk4) obj).a).d.k(f);
                break;
            case 4:
                fy8 fy8Var = (fy8) obj;
                flf flfVar = fy8Var.c;
                int i = flfVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        flfVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    flfVar.c(i - 1, true);
                }
                fy8Var.b = false;
                break;
            case 5:
                d1a d1aVar = ((v0a) obj).a;
                if (d1aVar.w0 != f) {
                    d1aVar.w0 = f;
                    d1aVar.r();
                    d1aVar.f.requestLayout();
                    break;
                }
                break;
            case 6:
                p1a p1aVar = (p1a) obj;
                p1aVar.i = f;
                fa4 fa4Var = p1aVar.f;
                if (fa4Var != null) {
                    fa4Var.R(f);
                    break;
                }
                break;
            default:
                ((dwa) ((ui2) obj).c).d.k(f);
                break;
        }
    }
}
