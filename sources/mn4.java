// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn4 b;

    public /* synthetic */ mn4(xn4 xn4Var, byte b) {
        this.a = b;
        this.b = xn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        xn4 xn4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = xn4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    xn4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = xn4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    xn4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (xn4Var.b() && xn4Var.c()) {
                    float f = xn4Var.S[0];
                    if (xn4Var.b.C(f >= ((float) xn4Var.A) * 0.5f, f, xn4Var.J) && !xn4Var.x) {
                        xn4Var.x = true;
                        xn4Var.q(true);
                        if (!xn4Var.z) {
                            xn4Var.z = true;
                            gl.e3(xn4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                gl.d3(new mn4(xn4Var, objArr == true ? 1 : 0));
                break;
            default:
                xn4Var.getClass();
                gl.d3(new mn4(xn4Var, b2));
                break;
        }
    }
}
