// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
