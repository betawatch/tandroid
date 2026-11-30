// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class om4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm4 b;

    public /* synthetic */ om4(zm4 zm4Var, byte b) {
        this.a = b;
        this.b = zm4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        zm4 zm4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = zm4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    zm4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = zm4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    zm4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (zm4Var.b() && zm4Var.c()) {
                    float f = zm4Var.S[0];
                    if (zm4Var.b.F(f >= ((float) zm4Var.A) * 0.5f, f, zm4Var.J) && !zm4Var.x) {
                        zm4Var.x = true;
                        zm4Var.q(true);
                        if (!zm4Var.z) {
                            zm4Var.z = true;
                            hl.e3(zm4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                hl.d3(new om4(zm4Var, objArr == true ? 1 : 0));
                break;
            default:
                zm4Var.getClass();
                hl.d3(new om4(zm4Var, b2));
                break;
        }
    }
}
