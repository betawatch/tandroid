// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an4 b;

    public /* synthetic */ rm4(an4 an4Var, byte b) {
        this.a = b;
        this.b = an4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        an4 an4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = an4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    an4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = an4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    an4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (an4Var.b() && an4Var.c()) {
                    float f = an4Var.S[0];
                    if (an4Var.b.F(f >= ((float) an4Var.A) * 0.5f, f, an4Var.J) && !an4Var.x) {
                        an4Var.x = true;
                        an4Var.q(true);
                        if (!an4Var.z) {
                            an4Var.z = true;
                            hm.d3(an4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                hm.c3(new rm4(an4Var, objArr == true ? 1 : 0));
                break;
            default:
                an4Var.getClass();
                hm.c3(new rm4(an4Var, b2));
                break;
        }
    }
}
