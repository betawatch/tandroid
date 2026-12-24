// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                r21 r21Var = (r21) obj;
                if (r21Var.a.getTranslationX() == f) {
                    r21Var.E.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                py8 py8Var = (py8) obj;
                byc bycVar = py8Var.c;
                int i = bycVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        bycVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    bycVar.c(i - 1, true);
                }
                py8Var.b = false;
                break;
            case 4:
                y1a y1aVar = ((n1a) obj).a;
                if (y1aVar.t0 != f) {
                    y1aVar.t0 = f;
                    y1aVar.r();
                    y1aVar.f.requestLayout();
                    break;
                }
                break;
            default:
                k2a k2aVar = (k2a) obj;
                k2aVar.i = f;
                o94 o94Var = k2aVar.f;
                if (o94Var != null) {
                    o94Var.R(f);
                    break;
                }
                break;
        }
    }
}
