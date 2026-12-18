// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt4 b;

    public /* synthetic */ dt4(nt4 nt4Var, byte b) {
        this.a = b;
        this.b = nt4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = nt4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    nt4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = nt4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    nt4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (nt4Var.b() && nt4Var.c()) {
                    float f = nt4Var.T[0];
                    if (nt4Var.b.y(f >= ((float) nt4Var.B) * 0.5f, f, nt4Var.K) && !nt4Var.y) {
                        nt4Var.y = true;
                        nt4Var.q(true);
                        if (!nt4Var.A) {
                            nt4Var.A = true;
                            cm.g3(nt4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                cm.f3(new dt4(nt4Var, objArr == true ? 1 : 0));
                break;
            default:
                nt4Var.getClass();
                cm.f3(new dt4(nt4Var, b2));
                break;
        }
    }
}
