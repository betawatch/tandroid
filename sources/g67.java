// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g67 extends qa9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ tl0 d;
    public final /* synthetic */ n00 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ yz7 h;

    public g67(yz7 yz7Var, Context context, tl0 tl0Var, n00 n00Var, boolean z) {
        this.h = yz7Var;
        this.c = context;
        this.d = tl0Var;
        this.e = n00Var;
        this.f = z;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((a77) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        s67 d;
        yz7 yz7Var = this.h;
        ArrayList arrayList = yz7Var.u0;
        a77 a77Var = (a77) arrayList.get((arrayList.size() - 1) - i);
        View view = ub9Var.a;
        if (!(view instanceof fc2)) {
            if (view instanceof fl1) {
                ((fl1) view).setMessageObject(a77Var);
                return;
            }
            return;
        }
        fc2 fc2Var = (fc2) view;
        v67 v67Var = yz7Var.v0;
        if (v67Var == null || (d = v67Var.d(a77Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        v67 v67Var2 = yz7Var.v0;
        fc2Var.z3(a77Var, v67Var2, v67Var2 != null, z, false, false);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        i67 i67Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new ba9(new e67(this, context, i67Var));
        }
        f67 f67Var = new f67(this, context, wec.t0, i67Var);
        f67Var.f6 = true;
        return new ba9(f67Var);
    }
}
