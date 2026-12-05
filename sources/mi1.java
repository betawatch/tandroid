// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mi1 extends sd9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ hvb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ oi1 f;

    public mi1(oi1 oi1Var, Activity activity, hvb hvbVar, int i) {
        this.f = oi1Var;
        this.c = activity;
        this.d = hvbVar;
        this.e = i;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        bh7 bh7Var = kh7.s1(this.e).H3;
        if (bh7Var == null) {
            return 0;
        }
        return bh7Var.c.size();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        ni1 ni1Var = (ni1) ue9Var.a;
        jwb.h(lvb.d6, this.d, ni1Var);
        boolean z = i == this.f.e;
        ni1Var.s = z;
        ni1Var.w.f(z, true);
        ni1Var.invalidate();
        bh7 bh7Var = kh7.s1(this.e).H3;
        if (bh7Var != null) {
            ArrayList arrayList = bh7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            ni1Var.a((ah7) arrayList.get(i));
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new dd9(new ni1(this.f, this.c));
    }
}
