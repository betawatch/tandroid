// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sn6 implements Runnable {
    public final /* synthetic */ co6 a;

    public sn6(co6 co6Var) {
        this.a = co6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co6 co6Var = this.a;
        if (co6Var.b == null) {
            return;
        }
        for (int i = 0; i < co6Var.b.getChildCount(); i++) {
            View childAt = co6Var.b.getChildAt(i);
            if (childAt instanceof zn6) {
                zn6 zn6Var = (zn6) childAt;
                if (zn6Var.J) {
                    zn6Var.b(zn6Var.n, zn6Var.r);
                }
            }
        }
        ol.e3(this, 500L);
    }
}
