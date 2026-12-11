// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i97 extends xe9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ cn0 d;
    public final /* synthetic */ v10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ c48 h;

    public i97(c48 c48Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = c48Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((ca7) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        u97 d;
        c48 c48Var = this.h;
        ArrayList arrayList = c48Var.u0;
        ca7 ca7Var = (ca7) arrayList.get((arrayList.size() - 1) - i);
        View view = zf9Var.a;
        if (!(view instanceof td2)) {
            if (view instanceof mm1) {
                ((mm1) view).setMessageObject(ca7Var);
                return;
            }
            return;
        }
        td2 td2Var = (td2) view;
        x97 x97Var = c48Var.v0;
        if (x97Var == null || (d = x97Var.d(ca7Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        x97 x97Var2 = c48Var.v0;
        td2Var.A3(ca7Var, x97Var2, x97Var2 != null, z, false, false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        k97 k97Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new ie9(new g97(this, context, k97Var));
        }
        h97 h97Var = new h97(this, context, djc.t0, k97Var);
        h97Var.h6 = true;
        return new ie9(h97Var);
    }
}
