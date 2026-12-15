// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                yw8 yw8Var = (yw8) obj;
                suc sucVar = yw8Var.c;
                int i = sucVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        sucVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    sucVar.c(i - 1, true);
                }
                yw8Var.b = false;
                break;
            case 4:
                d0a d0aVar = ((sz9) obj).a;
                if (d0aVar.t0 != f) {
                    d0aVar.t0 = f;
                    d0aVar.r();
                    d0aVar.f.requestLayout();
                    break;
                }
                break;
            default:
                p0a p0aVar = (p0a) obj;
                p0aVar.i = f;
                r94 r94Var = p0aVar.f;
                if (r94Var != null) {
                    r94Var.R(f);
                    break;
                }
                break;
        }
    }
}
