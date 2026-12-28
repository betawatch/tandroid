// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq4 b;

    public /* synthetic */ eq4(oq4 oq4Var, byte b) {
        this.a = b;
        this.b = oq4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        oq4 oq4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = oq4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    oq4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = oq4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    oq4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (oq4Var.b() && oq4Var.c()) {
                    float f = oq4Var.T[0];
                    if (oq4Var.b.x(f >= ((float) oq4Var.B) * 0.5f, f, oq4Var.K) && !oq4Var.y) {
                        oq4Var.y = true;
                        oq4Var.q(true);
                        if (!oq4Var.A) {
                            oq4Var.A = true;
                            nm.i3(oq4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                nm.h3(new eq4(oq4Var, objArr == true ? 1 : 0));
                break;
            default:
                oq4Var.getClass();
                nm.h3(new eq4(oq4Var, b2));
                break;
        }
    }
}
