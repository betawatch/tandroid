// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po4 b;

    public /* synthetic */ fo4(po4 po4Var, byte b) {
        this.a = b;
        this.b = po4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        po4 po4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = po4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    po4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = po4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    po4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (po4Var.b() && po4Var.c()) {
                    float f = po4Var.S[0];
                    if (po4Var.b.C(f >= ((float) po4Var.A) * 0.5f, f, po4Var.J) && !po4Var.x) {
                        po4Var.x = true;
                        po4Var.q(true);
                        if (!po4Var.z) {
                            po4Var.z = true;
                            ol.e3(po4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                ol.d3(new fo4(po4Var, objArr == true ? 1 : 0));
                break;
            default:
                po4Var.getClass();
                ol.d3(new fo4(po4Var, b2));
                break;
        }
    }
}
