package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g0 extends be9 {
    public final Context c;
    public rvb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // ie9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // ie9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // ie9
    public final void f() {
        this.d = this.f.f == 1 ? svb.J : svb.C0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            rvb rvbVar = this.d;
            qvb qvbVar = (qvb) this.e.get(i);
            innerAccentView.d = rvbVar;
            innerAccentView.e = qvbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        ewb ewbVar = (ewb) view;
        rvb rvbVar2 = this.d;
        int i2 = ewb.c;
        ewbVar.getClass();
        if (rvbVar2.X >= 8) {
            ewbVar.b = new int[]{rvbVar2.j(6), rvbVar2.j(4), rvbVar2.j(7), rvbVar2.j(2), rvbVar2.j(0), rvbVar2.j(5), rvbVar2.j(3)};
        } else {
            ewbVar.b = new int[7];
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new md9(new ewb(context)) : new md9(new ThemeActivity.InnerAccentView(context));
    }
}
