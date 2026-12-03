// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a87 extends lc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ rm0 d;
    public final /* synthetic */ m10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ t18 h;

    public a87(t18 t18Var, Context context, rm0 rm0Var, m10 m10Var, boolean z) {
        this.h = t18Var;
        this.c = context;
        this.d = rm0Var;
        this.e = m10Var;
        this.f = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((u87) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        m87 d;
        t18 t18Var = this.h;
        ArrayList arrayList = t18Var.u0;
        u87 u87Var = (u87) arrayList.get((arrayList.size() - 1) - i);
        View view = pd9Var.a;
        if (!(view instanceof md2)) {
            if (view instanceof fm1) {
                ((fm1) view).setMessageObject(u87Var);
                return;
            }
            return;
        }
        md2 md2Var = (md2) view;
        p87 p87Var = t18Var.v0;
        if (p87Var == null || (d = p87Var.d(u87Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        p87 p87Var2 = t18Var.v0;
        md2Var.z3(u87Var, p87Var2, p87Var2 != null, z, false, false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        c87 c87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new wb9(new y77(this, context, c87Var));
        }
        z77 z77Var = new z77(this, context, ygc.t0, c87Var);
        z77Var.i6 = true;
        return new wb9(z77Var);
    }
}
