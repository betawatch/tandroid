// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up4 b;

    public /* synthetic */ lp4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = up4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    up4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = up4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    up4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (up4Var.b() && up4Var.c()) {
                    float f = up4Var.S[0];
                    if (up4Var.b.T(f >= ((float) up4Var.A) * 0.5f, f, up4Var.J) && !up4Var.x) {
                        up4Var.x = true;
                        up4Var.q(true);
                        if (!up4Var.z) {
                            up4Var.z = true;
                            bm.g3(up4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                bm.f3(new lp4(up4Var, objArr == true ? 1 : 0));
                break;
            default:
                up4Var.getClass();
                bm.f3(new lp4(up4Var, b2));
                break;
        }
    }
}
