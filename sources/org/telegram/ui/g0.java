package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g0 extends k99 {
    public final Context c;
    public oqb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // r99
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // r99
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // r99
    public final void f() {
        this.d = this.f.f == 1 ? pqb.J : pqb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            oqb oqbVar = this.d;
            nqb nqbVar = (nqb) this.e.get(i);
            innerAccentView.d = oqbVar;
            innerAccentView.e = nqbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        brb brbVar = (brb) view;
        oqb oqbVar2 = this.d;
        int i2 = brb.c;
        brbVar.getClass();
        if (oqbVar2.X >= 8) {
            brbVar.b = new int[]{oqbVar2.j(6), oqbVar2.j(4), oqbVar2.j(7), oqbVar2.j(2), oqbVar2.j(0), oqbVar2.j(5), oqbVar2.j(3)};
        } else {
            brbVar.b = new int[7];
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new v89(new brb(context)) : new v89(new ThemeActivity.InnerAccentView(context));
    }
}
