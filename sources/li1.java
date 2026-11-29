// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class li1 extends t99 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ wqb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ni1 f;

    public li1(ni1 ni1Var, Activity activity, wqb wqbVar, int i) {
        this.f = ni1Var;
        this.c = activity;
        this.d = wqbVar;
        this.e = i;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        pe7 pe7Var = ye7.t1(this.e).F3;
        if (pe7Var == null) {
            return 0;
        }
        return pe7Var.c.size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        mi1 mi1Var = (mi1) xa9Var.a;
        asb.h(brb.d6, this.d, mi1Var);
        boolean z = i == this.f.e;
        mi1Var.s = z;
        mi1Var.w.f(z, true);
        mi1Var.invalidate();
        pe7 pe7Var = ye7.t1(this.e).F3;
        if (pe7Var != null) {
            ArrayList arrayList = pe7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            mi1Var.a((oe7) arrayList.get(i));
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new e99(new mi1(this.f, this.c));
    }
}
