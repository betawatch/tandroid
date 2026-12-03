// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mi1 extends kc9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ rtb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ oi1 f;

    public mi1(oi1 oi1Var, Activity activity, rtb rtbVar, int i) {
        this.f = oi1Var;
        this.c = activity;
        this.d = rtbVar;
        this.e = i;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        pg7 pg7Var = yg7.s1(this.e).F3;
        if (pg7Var == null) {
            return 0;
        }
        return pg7Var.c.size();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        ni1 ni1Var = (ni1) od9Var.a;
        uub.h(wtb.d6, this.d, ni1Var);
        boolean z = i == this.f.e;
        ni1Var.s = z;
        ni1Var.w.f(z, true);
        ni1Var.invalidate();
        pg7 pg7Var = yg7.s1(this.e).F3;
        if (pg7Var != null) {
            ArrayList arrayList = pg7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            ni1Var.a((og7) arrayList.get(i));
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        return new vb9(new ni1(this.f, this.c));
    }
}
