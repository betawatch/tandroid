// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rn6 implements Runnable {
    public final /* synthetic */ bo6 a;

    public rn6(bo6 bo6Var) {
        this.a = bo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bo6 bo6Var = this.a;
        if (bo6Var.b == null) {
            return;
        }
        for (int i = 0; i < bo6Var.b.getChildCount(); i++) {
            View childAt = bo6Var.b.getChildAt(i);
            if (childAt instanceof yn6) {
                yn6 yn6Var = (yn6) childAt;
                if (yn6Var.J) {
                    yn6Var.b(yn6Var.n, yn6Var.r);
                }
            }
        }
        ol.e3(this, 500L);
    }
}
