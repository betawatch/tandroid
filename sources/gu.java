// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                uw8 uw8Var = (uw8) obj;
                iuc iucVar = uw8Var.c;
                int i = iucVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        iucVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    iucVar.c(i - 1, true);
                }
                uw8Var.b = false;
                break;
            case 4:
                zz9 zz9Var = ((oz9) obj).a;
                if (zz9Var.t0 != f) {
                    zz9Var.t0 = f;
                    zz9Var.r();
                    zz9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                l0a l0aVar = (l0a) obj;
                l0aVar.i = f;
                o94 o94Var = l0aVar.f;
                if (o94Var != null) {
                    o94Var.R(f);
                    break;
                }
                break;
        }
    }
}
