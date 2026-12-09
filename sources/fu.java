// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fu(Object obj, float f, byte b) {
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
                ew8 ew8Var = (ew8) obj;
                ysc yscVar = ew8Var.c;
                int i = yscVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        yscVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    yscVar.c(i - 1, true);
                }
                ew8Var.b = false;
                break;
            case 4:
                dz9 dz9Var = ((sy9) obj).a;
                if (dz9Var.t0 != f) {
                    dz9Var.t0 = f;
                    dz9Var.r();
                    dz9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                pz9 pz9Var = (pz9) obj;
                pz9Var.i = f;
                b94 b94Var = pz9Var.f;
                if (b94Var != null) {
                    b94Var.R(f);
                    break;
                }
                break;
        }
    }
}
