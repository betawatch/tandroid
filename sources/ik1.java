// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ik1 extends on9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ bqd d;
    public final /* synthetic */ int e;
    public final /* synthetic */ kk1 f;

    public ik1(kk1 kk1Var, Activity activity, bqd bqdVar, int i) {
        this.f = kk1Var;
        this.c = activity;
        this.d = bqdVar;
        this.e = i;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        np7 np7Var = wp7.w1(this.e).K3;
        if (np7Var == null) {
            return 0;
        }
        return np7Var.c.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        jk1 jk1Var = (jk1) qo9Var.a;
        hrd.h(fqd.X5, this.d, jk1Var);
        boolean z = i == this.f.e;
        jk1Var.s = z;
        jk1Var.w.g(z, true);
        jk1Var.invalidate();
        np7 np7Var = wp7.w1(this.e).K3;
        if (np7Var != null) {
            ArrayList arrayList = np7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            jk1Var.a((mp7) arrayList.get(i));
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return new zm9(new jk1(this.f, this.c));
    }
}
