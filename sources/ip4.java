// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ip4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp4 b;

    public /* synthetic */ ip4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = rp4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    rp4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = rp4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    rp4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (rp4Var.b() && rp4Var.c()) {
                    float f = rp4Var.S[0];
                    if (rp4Var.b.T(f >= ((float) rp4Var.A) * 0.5f, f, rp4Var.J) && !rp4Var.x) {
                        rp4Var.x = true;
                        rp4Var.q(true);
                        if (!rp4Var.z) {
                            rp4Var.z = true;
                            bm.g3(rp4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                bm.f3(new ip4(rp4Var, objArr == true ? 1 : 0));
                break;
            default:
                rp4Var.getClass();
                bm.f3(new ip4(rp4Var, b2));
                break;
        }
    }
}
