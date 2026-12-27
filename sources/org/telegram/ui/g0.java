package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g0 extends on9 {
    public final Context c;
    public eqd d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // un9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // un9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // un9
    public final void f() {
        this.d = this.f.f == 1 ? fqd.J : fqd.B0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        View view = qo9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            eqd eqdVar = this.d;
            dqd dqdVar = (dqd) this.e.get(i);
            innerAccentView.d = eqdVar;
            innerAccentView.e = dqdVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        rqd rqdVar = (rqd) view;
        eqd eqdVar2 = this.d;
        int i2 = rqd.c;
        rqdVar.getClass();
        if (eqdVar2.a0 >= 8) {
            rqdVar.b = new int[]{eqdVar2.j(6), eqdVar2.j(4), eqdVar2.j(7), eqdVar2.j(2), eqdVar2.j(0), eqdVar2.j(5), eqdVar2.j(3)};
        } else {
            rqdVar.b = new int[7];
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new zm9(new rqd(context)) : new zm9(new ThemeActivity.InnerAccentView(context));
    }
}
