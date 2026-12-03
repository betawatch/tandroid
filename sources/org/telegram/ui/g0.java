package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g0 extends kc9 {
    public final Context c;
    public vtb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override // rc9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // rc9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // rc9
    public final void f() {
        this.d = this.f.f == 1 ? wtb.J : wtb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        View view = od9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            vtb vtbVar = this.d;
            utb utbVar = (utb) this.e.get(i);
            innerAccentView.d = vtbVar;
            innerAccentView.e = utbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        iub iubVar = (iub) view;
        vtb vtbVar2 = this.d;
        int i2 = iub.c;
        iubVar.getClass();
        if (vtbVar2.X >= 8) {
            iubVar.b = new int[]{vtbVar2.j(6), vtbVar2.j(4), vtbVar2.j(7), vtbVar2.j(2), vtbVar2.j(0), vtbVar2.j(5), vtbVar2.j(3)};
        } else {
            iubVar.b = new int[7];
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new vb9(new iub(context)) : new vb9(new ThemeActivity.InnerAccentView(context));
    }
}
