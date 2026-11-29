package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g0 extends t99 {
    public final Context c;
    public arb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // aa9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // aa9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // aa9
    public final void f() {
        this.d = this.f.f == 1 ? brb.J : brb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        View view = xa9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            arb arbVar = this.d;
            zqb zqbVar = (zqb) this.e.get(i);
            innerAccentView.d = arbVar;
            innerAccentView.e = zqbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        orb orbVar = (orb) view;
        arb arbVar2 = this.d;
        int i2 = orb.c;
        orbVar.getClass();
        if (arbVar2.X >= 8) {
            orbVar.b = new int[]{arbVar2.j(6), arbVar2.j(4), arbVar2.j(7), arbVar2.j(2), arbVar2.j(0), arbVar2.j(5), arbVar2.j(3)};
        } else {
            orbVar.b = new int[7];
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new e99(new orb(context)) : new e99(new ThemeActivity.InnerAccentView(context));
    }
}
