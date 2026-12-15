package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g0 extends dg9 {
    public final Context c;
    public dyb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // jg9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // jg9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // jg9
    public final void f() {
        this.d = this.f.f == 1 ? eyb.J : eyb.A0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        View view = fh9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            dyb dybVar = this.d;
            cyb cybVar = (cyb) this.e.get(i);
            innerAccentView.d = dybVar;
            innerAccentView.e = cybVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        qyb qybVar = (qyb) view;
        dyb dybVar2 = this.d;
        int i2 = qyb.c;
        qybVar.getClass();
        if (dybVar2.X >= 8) {
            qybVar.b = new int[]{dybVar2.j(6), dybVar2.j(4), dybVar2.j(7), dybVar2.j(2), dybVar2.j(0), dybVar2.j(5), dybVar2.j(3)};
        } else {
            qybVar.b = new int[7];
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new of9(new qyb(context)) : new of9(new ThemeActivity.InnerAccentView(context));
    }
}
