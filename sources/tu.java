// default package

import org.telegram.ui.l;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tu(Object obj, float f, byte b) {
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
                o21 o21Var = (o21) obj;
                if (o21Var.a.getTranslationX() == f) {
                    o21Var.H.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                ((ik7) ((ya3) obj).b).d.m(f);
                break;
            case 4:
                cq8 cq8Var = (cq8) obj;
                gtf gtfVar = cq8Var.c;
                int i = gtfVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        gtfVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    gtfVar.c(i - 1, true);
                }
                cq8Var.b = false;
                break;
            case 5:
                vq9 vq9Var = ((oq9) obj).a;
                if (vq9Var.w0 != f) {
                    vq9Var.w0 = f;
                    vq9Var.r();
                    vq9Var.f.requestLayout();
                    break;
                }
                break;
            case 6:
                ir9 ir9Var = (ir9) obj;
                ir9Var.i = f;
                m64 m64Var = ir9Var.f;
                if (m64Var != null) {
                    m64Var.R(f);
                    break;
                }
                break;
            default:
                ((pka) ((mg2) obj).c).d.m(f);
                break;
        }
    }
}
