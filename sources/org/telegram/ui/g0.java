package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g0 extends xe9 {
    public final Context c;
    public iwb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // df9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // df9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // df9
    public final void f() {
        this.d = this.f.f == 1 ? jwb.J : jwb.C0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            iwb iwbVar = this.d;
            hwb hwbVar = (hwb) this.e.get(i);
            innerAccentView.d = iwbVar;
            innerAccentView.e = hwbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        vwb vwbVar = (vwb) view;
        iwb iwbVar2 = this.d;
        int i2 = vwb.c;
        vwbVar.getClass();
        if (iwbVar2.X >= 8) {
            vwbVar.b = new int[]{iwbVar2.j(6), iwbVar2.j(4), iwbVar2.j(7), iwbVar2.j(2), iwbVar2.j(0), iwbVar2.j(5), iwbVar2.j(3)};
        } else {
            vwbVar.b = new int[7];
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new ie9(new vwb(context)) : new ie9(new ThemeActivity.InnerAccentView(context));
    }
}
