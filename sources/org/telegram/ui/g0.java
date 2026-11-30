package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g0 extends qa9 {
    public final Context c;
    public wrb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // xa9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // xa9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // xa9
    public final void f() {
        this.d = this.f.f == 1 ? xrb.J : xrb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            wrb wrbVar = this.d;
            vrb vrbVar = (vrb) this.e.get(i);
            innerAccentView.d = wrbVar;
            innerAccentView.e = vrbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        jsb jsbVar = (jsb) view;
        wrb wrbVar2 = this.d;
        int i2 = jsb.c;
        jsbVar.getClass();
        if (wrbVar2.X >= 8) {
            jsbVar.b = new int[]{wrbVar2.j(6), wrbVar2.j(4), wrbVar2.j(7), wrbVar2.j(2), wrbVar2.j(0), wrbVar2.j(5), wrbVar2.j(3)};
        } else {
            jsbVar.b = new int[7];
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new ba9(new jsb(context)) : new ba9(new ThemeActivity.InnerAccentView(context));
    }
}
