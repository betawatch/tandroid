// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jk1 extends no9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ krd d;
    public final /* synthetic */ int e;
    public final /* synthetic */ lk1 f;

    public jk1(lk1 lk1Var, Activity activity, krd krdVar, int i) {
        this.f = lk1Var;
        this.c = activity;
        this.d = krdVar;
        this.e = i;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        bq7 bq7Var = kq7.w1(this.e).K3;
        if (bq7Var == null) {
            return 0;
        }
        return bq7Var.c.size();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        kk1 kk1Var = (kk1) pp9Var.a;
        qsd.h(ord.X5, this.d, kk1Var);
        boolean z = i == this.f.e;
        kk1Var.s = z;
        kk1Var.w.g(z, true);
        kk1Var.invalidate();
        bq7 bq7Var = kq7.w1(this.e).K3;
        if (bq7Var != null) {
            ArrayList arrayList = bq7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            kk1Var.a((aq7) arrayList.get(i));
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new yn9(new kk1(this.f, this.c));
    }
}
