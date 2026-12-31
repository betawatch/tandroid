package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d0 extends qb9 {
    public final Context c;
    public zue d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public d0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override // vb9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // vb9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // vb9
    public final void f() {
        this.d = this.f.f == 1 ? ave.J : ave.B0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        View view = rc9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            zue zueVar = this.d;
            yue yueVar = (yue) this.e.get(i);
            innerAccentView.d = zueVar;
            innerAccentView.e = yueVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        lve lveVar = (lve) view;
        zue zueVar2 = this.d;
        int i2 = lve.c;
        lveVar.getClass();
        if (zueVar2.a0 >= 8) {
            lveVar.b = new int[]{zueVar2.j(6), zueVar2.j(4), zueVar2.j(7), zueVar2.j(2), zueVar2.j(0), zueVar2.j(5), zueVar2.j(3)};
        } else {
            lveVar.b = new int[7];
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new bb9(new lve(context)) : new bb9(new ThemeActivity.InnerAccentView(context));
    }
}
