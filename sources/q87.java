// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q87 extends be9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ wm0 d;
    public final /* synthetic */ r10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ h38 h;

    public q87(h38 h38Var, Context context, wm0 wm0Var, r10 r10Var, boolean z) {
        this.h = h38Var;
        this.c = context;
        this.d = wm0Var;
        this.e = r10Var;
        this.f = z;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((k97) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        c97 d;
        h38 h38Var = this.h;
        ArrayList arrayList = h38Var.u0;
        k97 k97Var = (k97) arrayList.get((arrayList.size() - 1) - i);
        View view = ef9Var.a;
        if (!(view instanceof qd2)) {
            if (view instanceof km1) {
                ((km1) view).setMessageObject(k97Var);
                return;
            }
            return;
        }
        qd2 qd2Var = (qd2) view;
        f97 f97Var = h38Var.v0;
        if (f97Var == null || (d = f97Var.d(k97Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        f97 f97Var2 = h38Var.v0;
        qd2Var.w3(k97Var, f97Var2, f97Var2 != null, z, false, false);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        s87 s87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new md9(new o87(this, context, s87Var));
        }
        p87 p87Var = new p87(this, context, uic.t0, s87Var);
        p87Var.h6 = true;
        return new md9(p87Var);
    }
}
