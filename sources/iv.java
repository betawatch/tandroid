// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                m41 m41Var = (m41) obj;
                if (m41Var.a.getTranslationX() == f) {
                    m41Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((fx7) ((lo4) obj).b).d.k(f);
                break;
            case 4:
                g59 g59Var = (g59) obj;
                l7d l7dVar = g59Var.c;
                int i = l7dVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        l7dVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    l7dVar.c(i - 1, true);
                }
                g59Var.b = false;
                break;
            case 5:
                f9a f9aVar = ((u8a) obj).a;
                if (f9aVar.w0 != f) {
                    f9aVar.w0 = f;
                    f9aVar.r();
                    f9aVar.f.requestLayout();
                    break;
                }
                break;
            case 6:
                s9a s9aVar = (s9a) obj;
                s9aVar.i = f;
                ae4 ae4Var = s9aVar.f;
                if (ae4Var != null) {
                    ae4Var.R(f);
                    break;
                }
                break;
            default:
                ((r5b) ((pl2) obj).c).d.k(f);
                break;
        }
    }
}
