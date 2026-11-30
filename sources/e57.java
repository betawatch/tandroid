// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e57 extends k99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ tl0 d;
    public final /* synthetic */ n00 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ry7 h;

    public e57(ry7 ry7Var, Context context, tl0 tl0Var, n00 n00Var, boolean z) {
        this.h = ry7Var;
        this.c = context;
        this.d = tl0Var;
        this.e = n00Var;
        this.f = z;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
    public final int b() {
        return this.h.u0.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((y57) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        boolean z;
        q57 d;
        ry7 ry7Var = this.h;
        ArrayList arrayList = ry7Var.u0;
        y57 y57Var = (y57) arrayList.get((arrayList.size() - 1) - i);
        View view = na9Var.a;
        if (!(view instanceof ec2)) {
            if (view instanceof fl1) {
                ((fl1) view).setMessageObject(y57Var);
                return;
            }
            return;
        }
        ec2 ec2Var = (ec2) view;
        t57 t57Var = ry7Var.v0;
        if (t57Var == null || (d = t57Var.d(y57Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        t57 t57Var2 = ry7Var.v0;
        ec2Var.z3(y57Var, t57Var2, t57Var2 != null, z, false, false);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        g57 g57Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new v89(new c57(this, context, g57Var));
        }
        d57 d57Var = new d57(this, context, pdc.t0, g57Var);
        d57Var.f6 = true;
        return new v89(d57Var);
    }
}
