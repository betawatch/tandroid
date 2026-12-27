// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu4 b;

    public /* synthetic */ bu4(lu4 lu4Var, byte b) {
        this.a = b;
        this.b = lu4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        lu4 lu4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = lu4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    lu4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = lu4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    lu4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (lu4Var.b() && lu4Var.c()) {
                    float f = lu4Var.T[0];
                    if (lu4Var.b.z(f >= ((float) lu4Var.B) * 0.5f, f, lu4Var.K) && !lu4Var.y) {
                        lu4Var.y = true;
                        lu4Var.q(true);
                        if (!lu4Var.A) {
                            lu4Var.A = true;
                            an.i3(lu4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                an.h3(new bu4(lu4Var, objArr == true ? 1 : 0));
                break;
            default:
                lu4Var.getClass();
                an.h3(new bu4(lu4Var, b2));
                break;
        }
    }
}
