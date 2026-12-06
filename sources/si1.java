// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class si1 extends be9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ nvb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ui1 f;

    public si1(ui1 ui1Var, Activity activity, nvb nvbVar, int i) {
        this.f = ui1Var;
        this.c = activity;
        this.d = nvbVar;
        this.e = i;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        hh7 hh7Var = qh7.s1(this.e).H3;
        if (hh7Var == null) {
            return 0;
        }
        return hh7Var.c.size();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        ti1 ti1Var = (ti1) ef9Var.a;
        qwb.h(svb.d6, this.d, ti1Var);
        boolean z = i == this.f.e;
        ti1Var.s = z;
        ti1Var.w.f(z, true);
        ti1Var.invalidate();
        hh7 hh7Var = qh7.s1(this.e).H3;
        if (hh7Var != null) {
            ArrayList arrayList = hh7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            ti1Var.a((gh7) arrayList.get(i));
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new md9(new ti1(this.f, this.c));
    }
}
