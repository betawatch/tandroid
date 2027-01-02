package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d0 extends z79 {
    public final Context c;
    public dve d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public d0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // d89
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // d89
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // d89
    public final void f() {
        this.d = this.f.f == 1 ? eve.J : eve.B0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        View view = z89Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            dve dveVar = this.d;
            cve cveVar = (cve) this.e.get(i);
            innerAccentView.d = dveVar;
            innerAccentView.e = cveVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        pve pveVar = (pve) view;
        dve dveVar2 = this.d;
        int i2 = pve.c;
        pveVar.getClass();
        if (dveVar2.a0 >= 8) {
            pveVar.b = new int[]{dveVar2.j(6), dveVar2.j(4), dveVar2.j(7), dveVar2.j(2), dveVar2.j(0), dveVar2.j(5), dveVar2.j(3)};
        } else {
            pveVar.b = new int[7];
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new k79(new pve(context)) : new k79(new ThemeActivity.InnerAccentView(context));
    }
}
