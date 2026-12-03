package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g0 extends lc9 {
    public final Context c;
    public vtb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // sc9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // sc9
    public final void f() {
        this.d = this.f.f == 1 ? wtb.J : wtb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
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

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new wb9(new iub(context)) : new wb9(new ThemeActivity.InnerAccentView(context));
    }
}
