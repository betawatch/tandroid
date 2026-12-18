// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rj1 extends an9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ f6c d;
    public final /* synthetic */ int e;
    public final /* synthetic */ tj1 f;

    public rj1(tj1 tj1Var, Activity activity, f6c f6cVar, int i) {
        this.f = tj1Var;
        this.c = activity;
        this.d = f6cVar;
        this.e = i;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // gn9
    public final int b() {
        vo7 vo7Var = ep7.s1(this.e).K3;
        if (vo7Var == null) {
            return 0;
        }
        return vo7Var.c.size();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        sj1 sj1Var = (sj1) co9Var.a;
        m7c.h(j6c.X5, this.d, sj1Var);
        boolean z = i == this.f.e;
        sj1Var.s = z;
        sj1Var.w.f(z, true);
        sj1Var.invalidate();
        vo7 vo7Var = ep7.s1(this.e).K3;
        if (vo7Var != null) {
            ArrayList arrayList = vo7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            sj1Var.a((uo7) arrayList.get(i));
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        return new lm9(new sj1(this.f, this.c));
    }
}
