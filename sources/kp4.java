// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp4 b;

    public /* synthetic */ kp4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = tp4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    tp4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = tp4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    tp4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (tp4Var.b() && tp4Var.c()) {
                    float f = tp4Var.S[0];
                    if (tp4Var.b.T(f >= ((float) tp4Var.A) * 0.5f, f, tp4Var.J) && !tp4Var.x) {
                        tp4Var.x = true;
                        tp4Var.q(true);
                        if (!tp4Var.z) {
                            tp4Var.z = true;
                            bm.g3(tp4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                bm.f3(new kp4(tp4Var, objArr == true ? 1 : 0));
                break;
            default:
                tp4Var.getClass();
                bm.f3(new kp4(tp4Var, b2));
                break;
        }
    }
}
