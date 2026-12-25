// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dx6 implements Runnable {
    public final /* synthetic */ nx6 a;

    public dx6(nx6 nx6Var) {
        this.a = nx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nx6 nx6Var = this.a;
        if (nx6Var.b == null) {
            return;
        }
        for (int i = 0; i < nx6Var.b.getChildCount(); i++) {
            View childAt = nx6Var.b.getChildAt(i);
            if (childAt instanceof kx6) {
                kx6 kx6Var = (kx6) childAt;
                if (kx6Var.M) {
                    kx6Var.b(kx6Var.n, kx6Var.r);
                }
            }
        }
        cn.h3(this, 500L);
    }
}
