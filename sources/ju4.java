// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ju4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su4 b;

    public /* synthetic */ ju4(su4 su4Var, byte b) {
        this.a = b;
        this.b = su4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        su4 su4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = su4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    su4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = su4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    su4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (su4Var.b() && su4Var.c()) {
                    float f = su4Var.T[0];
                    if (su4Var.b.z(f >= ((float) su4Var.B) * 0.5f, f, su4Var.K) && !su4Var.y) {
                        su4Var.y = true;
                        su4Var.q(true);
                        if (!su4Var.A) {
                            su4Var.A = true;
                            cn.h3(su4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                cn.g3(new ju4(su4Var, objArr == true ? 1 : 0));
                break;
            default:
                su4Var.getClass();
                cn.g3(new ju4(su4Var, b2));
                break;
        }
    }
}
