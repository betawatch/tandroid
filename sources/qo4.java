// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class qo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap4 b;

    public /* synthetic */ qo4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = ap4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    ap4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = ap4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    ap4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (ap4Var.b() && ap4Var.c()) {
                    float f = ap4Var.S[0];
                    if (ap4Var.b.J(f >= ((float) ap4Var.A) * 0.5f, f, ap4Var.J) && !ap4Var.x) {
                        ap4Var.x = true;
                        ap4Var.q(true);
                        if (!ap4Var.z) {
                            ap4Var.z = true;
                            ul.f3(ap4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                ul.e3(new qo4(ap4Var, objArr == true ? 1 : 0));
                break;
            default:
                ap4Var.getClass();
                ul.e3(new qo4(ap4Var, b2));
                break;
        }
    }
}
