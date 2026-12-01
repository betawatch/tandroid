// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g77 extends sb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ em0 d;
    public final /* synthetic */ y00 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ c18 h;

    public g77(c18 c18Var, Context context, em0 em0Var, y00 y00Var, boolean z) {
        this.h = c18Var;
        this.c = context;
        this.d = em0Var;
        this.e = y00Var;
        this.f = z;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((a87) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        s77 d;
        c18 c18Var = this.h;
        ArrayList arrayList = c18Var.u0;
        a87 a87Var = (a87) arrayList.get((arrayList.size() - 1) - i);
        View view = yc9Var.a;
        if (!(view instanceof yc2)) {
            if (view instanceof rl1) {
                ((rl1) view).setMessageObject(a87Var);
                return;
            }
            return;
        }
        yc2 yc2Var = (yc2) view;
        v77 v77Var = c18Var.v0;
        if (v77Var == null || (d = v77Var.d(a87Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        v77 v77Var2 = c18Var.v0;
        yc2Var.z3(a87Var, v77Var2, v77Var2 != null, z, false, false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        i77 i77Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new db9(new e77(this, context, i77Var));
        }
        f77 f77Var = new f77(this, context, bgc.t0, i77Var);
        f77Var.f6 = true;
        return new db9(f77Var);
    }
}
