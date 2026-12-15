// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jq6 implements Runnable {
    public final /* synthetic */ tq6 a;

    public jq6(tq6 tq6Var) {
        this.a = tq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tq6 tq6Var = this.a;
        if (tq6Var.b == null) {
            return;
        }
        for (int i = 0; i < tq6Var.b.getChildCount(); i++) {
            View childAt = tq6Var.b.getChildAt(i);
            if (childAt instanceof qq6) {
                qq6 qq6Var = (qq6) childAt;
                if (qq6Var.J) {
                    qq6Var.b(qq6Var.n, qq6Var.r);
                }
            }
        }
        bm.g3(this, 500L);
    }
}
