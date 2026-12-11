// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pp6 implements Runnable {
    public final /* synthetic */ zp6 a;

    public pp6(zp6 zp6Var) {
        this.a = zp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zp6 zp6Var = this.a;
        if (zp6Var.b == null) {
            return;
        }
        for (int i = 0; i < zp6Var.b.getChildCount(); i++) {
            View childAt = zp6Var.b.getChildAt(i);
            if (childAt instanceof wp6) {
                wp6 wp6Var = (wp6) childAt;
                if (wp6Var.J) {
                    wp6Var.b(wp6Var.n, wp6Var.r);
                }
            }
        }
        am.g3(this, 500L);
    }
}
