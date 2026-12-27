// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu4 b;

    public /* synthetic */ cu4(mu4 mu4Var, byte b) {
        this.a = b;
        this.b = mu4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        mu4 mu4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = mu4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    mu4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = mu4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    mu4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (mu4Var.b() && mu4Var.c()) {
                    float f = mu4Var.T[0];
                    if (mu4Var.b.z(f >= ((float) mu4Var.B) * 0.5f, f, mu4Var.K) && !mu4Var.y) {
                        mu4Var.y = true;
                        mu4Var.q(true);
                        if (!mu4Var.A) {
                            mu4Var.A = true;
                            an.i3(mu4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                an.h3(new cu4(mu4Var, objArr == true ? 1 : 0));
                break;
            default:
                mu4Var.getClass();
                an.h3(new cu4(mu4Var, b2));
                break;
        }
    }
}
