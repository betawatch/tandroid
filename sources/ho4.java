// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ho4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro4 b;

    public /* synthetic */ ho4(ro4 ro4Var, byte b) {
        this.a = b;
        this.b = ro4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        ro4 ro4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = ro4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    ro4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = ro4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    ro4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (ro4Var.b() && ro4Var.c()) {
                    float f = ro4Var.S[0];
                    if (ro4Var.b.C(f >= ((float) ro4Var.A) * 0.5f, f, ro4Var.J) && !ro4Var.x) {
                        ro4Var.x = true;
                        ro4Var.q(true);
                        if (!ro4Var.z) {
                            ro4Var.z = true;
                            pl.f3(ro4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                pl.e3(new ho4(ro4Var, objArr == true ? 1 : 0));
                break;
            default:
                ro4Var.getClass();
                pl.e3(new ho4(ro4Var, b2));
                break;
        }
    }
}
