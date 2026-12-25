// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class hu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu4 b;

    public /* synthetic */ hu4(qu4 qu4Var, byte b) {
        this.a = b;
        this.b = qu4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        qu4 qu4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = qu4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    qu4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = qu4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    qu4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (qu4Var.b() && qu4Var.c()) {
                    float f = qu4Var.T[0];
                    if (qu4Var.b.z(f >= ((float) qu4Var.B) * 0.5f, f, qu4Var.K) && !qu4Var.y) {
                        qu4Var.y = true;
                        qu4Var.q(true);
                        if (!qu4Var.A) {
                            qu4Var.A = true;
                            cn.h3(qu4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                cn.g3(new hu4(qu4Var, objArr == true ? 1 : 0));
                break;
            default:
                qu4Var.getClass();
                cn.g3(new hu4(qu4Var, b2));
                break;
        }
    }
}
