// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ax8 ax8Var = (ax8) obj;
                uuc uucVar = ax8Var.c;
                int i = uucVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        uucVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    uucVar.c(i - 1, true);
                }
                ax8Var.b = false;
                break;
            case 4:
                f0a f0aVar = ((uz9) obj).a;
                if (f0aVar.t0 != f) {
                    f0aVar.t0 = f;
                    f0aVar.r();
                    f0aVar.f.requestLayout();
                    break;
                }
                break;
            default:
                r0a r0aVar = (r0a) obj;
                r0aVar.i = f;
                r94 r94Var = r0aVar.f;
                if (r94Var != null) {
                    r94Var.R(f);
                    break;
                }
                break;
        }
    }
}
