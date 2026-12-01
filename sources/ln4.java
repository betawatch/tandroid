// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ln4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn4 b;

    public /* synthetic */ ln4(wn4 wn4Var, byte b) {
        this.a = b;
        this.b = wn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        wn4 wn4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = wn4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    wn4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = wn4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    wn4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (wn4Var.b() && wn4Var.c()) {
                    float f = wn4Var.S[0];
                    if (wn4Var.b.C(f >= ((float) wn4Var.A) * 0.5f, f, wn4Var.J) && !wn4Var.x) {
                        wn4Var.x = true;
                        wn4Var.q(true);
                        if (!wn4Var.z) {
                            wn4Var.z = true;
                            gl.e3(wn4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                gl.d3(new ln4(wn4Var, objArr == true ? 1 : 0));
                break;
            default:
                wn4Var.getClass();
                gl.d3(new ln4(wn4Var, b2));
                break;
        }
    }
}
