// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nh1 extends k99 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ kqb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ph1 f;

    public nh1(ph1 ph1Var, Activity activity, kqb kqbVar, int i) {
        this.f = ph1Var;
        this.c = activity;
        this.d = kqbVar;
        this.e = i;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
    public final int b() {
        td7 td7Var = ce7.s1(this.e).F3;
        if (td7Var == null) {
            return 0;
        }
        return td7Var.c.size();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        oh1 oh1Var = (oh1) na9Var.a;
        nrb.h(pqb.d6, this.d, oh1Var);
        boolean z = i == this.f.e;
        oh1Var.s = z;
        oh1Var.w.f(z, true);
        oh1Var.invalidate();
        td7 td7Var = ce7.s1(this.e).F3;
        if (td7Var != null) {
            ArrayList arrayList = td7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            oh1Var.a((sd7) arrayList.get(i));
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        return new v89(new oh1(this.f, this.c));
    }
}
