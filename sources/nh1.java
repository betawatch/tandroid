// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nh1 extends qa9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ trb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ph1 f;

    public nh1(ph1 ph1Var, Activity activity, trb trbVar, int i) {
        this.f = ph1Var;
        this.c = activity;
        this.d = trbVar;
        this.e = i;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        ve7 ve7Var = ef7.s1(this.e).F3;
        if (ve7Var == null) {
            return 0;
        }
        return ve7Var.c.size();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        oh1 oh1Var = (oh1) ub9Var.a;
        vsb.h(xrb.d6, this.d, oh1Var);
        boolean z = i == this.f.e;
        oh1Var.s = z;
        oh1Var.w.f(z, true);
        oh1Var.invalidate();
        ve7 ve7Var = ef7.s1(this.e).F3;
        if (ve7Var != null) {
            ArrayList arrayList = ve7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            oh1Var.a((ue7) arrayList.get(i));
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ba9(new oh1(this.f, this.c));
    }
}
