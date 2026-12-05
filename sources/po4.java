// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class po4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo4 b;

    public /* synthetic */ po4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = zo4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    zo4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = zo4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    zo4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (zo4Var.b() && zo4Var.c()) {
                    float f = zo4Var.S[0];
                    if (zo4Var.b.A(f >= ((float) zo4Var.A) * 0.5f, f, zo4Var.J) && !zo4Var.x) {
                        zo4Var.x = true;
                        zo4Var.q(true);
                        if (!zo4Var.z) {
                            zo4Var.z = true;
                            pl.f3(zo4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                pl.e3(new po4(zo4Var, objArr == true ? 1 : 0));
                break;
            default:
                zo4Var.getClass();
                pl.e3(new po4(zo4Var, b2));
                break;
        }
    }
}
