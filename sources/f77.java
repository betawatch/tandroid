// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class f77 extends tb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ em0 d;
    public final /* synthetic */ y00 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ d18 h;

    public f77(d18 d18Var, Context context, em0 em0Var, y00 y00Var, boolean z) {
        this.h = d18Var;
        this.c = context;
        this.d = em0Var;
        this.e = y00Var;
        this.f = z;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // cc9
    public final int d(int i) {
        return ((z77) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        r77 d;
        d18 d18Var = this.h;
        ArrayList arrayList = d18Var.u0;
        z77 z77Var = (z77) arrayList.get((arrayList.size() - 1) - i);
        View view = zc9Var.a;
        if (!(view instanceof yc2)) {
            if (view instanceof rl1) {
                ((rl1) view).setMessageObject(z77Var);
                return;
            }
            return;
        }
        yc2 yc2Var = (yc2) view;
        u77 u77Var = d18Var.v0;
        if (u77Var == null || (d = u77Var.d(z77Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        u77 u77Var2 = d18Var.v0;
        yc2Var.z3(z77Var, u77Var2, u77Var2 != null, z, false, false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        h77 h77Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new eb9(new d77(this, context, h77Var));
        }
        e77 e77Var = new e77(this, context, dgc.t0, h77Var);
        e77Var.f6 = true;
        return new eb9(e77Var);
    }
}
