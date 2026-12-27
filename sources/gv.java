// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                f41 f41Var = (f41) obj;
                if (f41Var.a.getTranslationX() == f) {
                    f41Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((nw7) ((jc5) obj).b).d.l(f);
                break;
            case 4:
                c49 c49Var = (c49) obj;
                dpe dpeVar = c49Var.c;
                int i = dpeVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        dpeVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    dpeVar.c(i - 1, true);
                }
                c49Var.b = false;
                break;
            case 5:
                z7a z7aVar = ((o7a) obj).a;
                if (z7aVar.w0 != f) {
                    z7aVar.w0 = f;
                    z7aVar.r();
                    z7aVar.f.requestLayout();
                    break;
                }
                break;
            case 6:
                m8a m8aVar = (m8a) obj;
                m8aVar.i = f;
                sd4 sd4Var = m8aVar.f;
                if (sd4Var != null) {
                    sd4Var.R(f);
                    break;
                }
                break;
            default:
                ((l4b) ((fl2) obj).c).d.l(f);
                break;
        }
    }
}
