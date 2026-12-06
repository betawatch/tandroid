// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jo6 implements Runnable {
    public final /* synthetic */ to6 a;

    public jo6(to6 to6Var) {
        this.a = to6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        to6 to6Var = this.a;
        if (to6Var.b == null) {
            return;
        }
        for (int i = 0; i < to6Var.b.getChildCount(); i++) {
            View childAt = to6Var.b.getChildAt(i);
            if (childAt instanceof qo6) {
                qo6 qo6Var = (qo6) childAt;
                if (qo6Var.J) {
                    qo6Var.b(qo6Var.n, qo6Var.r);
                }
            }
        }
        ul.f3(this, 500L);
    }
}
