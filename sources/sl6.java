// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sl6 implements Runnable {
    public final /* synthetic */ cm6 a;

    public sl6(cm6 cm6Var) {
        this.a = cm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cm6 cm6Var = this.a;
        if (cm6Var.b == null) {
            return;
        }
        for (int i = 0; i < cm6Var.b.getChildCount(); i++) {
            View childAt = cm6Var.b.getChildAt(i);
            if (childAt instanceof zl6) {
                zl6 zl6Var = (zl6) childAt;
                if (zl6Var.J) {
                    zl6Var.b(zl6Var.n, zl6Var.r);
                }
            }
        }
        hm.d3(this, 500L);
    }
}
