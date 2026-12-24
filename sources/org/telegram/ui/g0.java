package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g0 extends to9 {
    public final Context c;
    public k8c d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // zo9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // zo9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // zo9
    public final void f() {
        this.d = this.f.f == 1 ? l8c.J : l8c.B0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        View view = vp9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            k8c k8cVar = this.d;
            j8c j8cVar = (j8c) this.e.get(i);
            innerAccentView.d = k8cVar;
            innerAccentView.e = j8cVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        x8c x8cVar = (x8c) view;
        k8c k8cVar2 = this.d;
        int i2 = x8c.c;
        x8cVar.getClass();
        if (k8cVar2.a0 >= 8) {
            x8cVar.b = new int[]{k8cVar2.j(6), k8cVar2.j(4), k8cVar2.j(7), k8cVar2.j(2), k8cVar2.j(0), k8cVar2.j(5), k8cVar2.j(3)};
        } else {
            x8cVar.b = new int[7];
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new eo9(new x8c(context)) : new eo9(new ThemeActivity.InnerAccentView(context));
    }
}
