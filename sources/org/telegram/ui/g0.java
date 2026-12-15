package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g0 extends zf9 {
    public final Context c;
    public uxb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // fg9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // fg9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // fg9
    public final void f() {
        this.d = this.f.f == 1 ? vxb.J : vxb.A0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        View view = bh9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            uxb uxbVar = this.d;
            txb txbVar = (txb) this.e.get(i);
            innerAccentView.d = uxbVar;
            innerAccentView.e = txbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        hyb hybVar = (hyb) view;
        uxb uxbVar2 = this.d;
        int i2 = hyb.c;
        hybVar.getClass();
        if (uxbVar2.X >= 8) {
            hybVar.b = new int[]{uxbVar2.j(6), uxbVar2.j(4), uxbVar2.j(7), uxbVar2.j(2), uxbVar2.j(0), uxbVar2.j(5), uxbVar2.j(3)};
        } else {
            hybVar.b = new int[7];
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new kf9(new hyb(context)) : new kf9(new ThemeActivity.InnerAccentView(context));
    }
}
