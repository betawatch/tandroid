// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class uo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep4 b;

    public /* synthetic */ uo4(ep4 ep4Var, byte b) {
        this.a = b;
        this.b = ep4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        ep4 ep4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = ep4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    ep4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = ep4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    ep4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (ep4Var.b() && ep4Var.c()) {
                    float f = ep4Var.S[0];
                    if (ep4Var.b.H(f >= ((float) ep4Var.A) * 0.5f, f, ep4Var.J) && !ep4Var.x) {
                        ep4Var.x = true;
                        ep4Var.q(true);
                        if (!ep4Var.z) {
                            ep4Var.z = true;
                            am.g3(ep4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                am.f3(new uo4(ep4Var, objArr == true ? 1 : 0));
                break;
            default:
                ep4Var.getClass();
                am.f3(new uo4(ep4Var, b2));
                break;
        }
    }
}
