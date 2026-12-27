package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g0 extends no9 {
    public final Context c;
    public nrd d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // to9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // to9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // to9
    public final void f() {
        this.d = this.f.f == 1 ? ord.J : ord.B0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            nrd nrdVar = this.d;
            mrd mrdVar = (mrd) this.e.get(i);
            innerAccentView.d = nrdVar;
            innerAccentView.e = mrdVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        asd asdVar = (asd) view;
        nrd nrdVar2 = this.d;
        int i2 = asd.c;
        asdVar.getClass();
        if (nrdVar2.a0 >= 8) {
            asdVar.b = new int[]{nrdVar2.j(6), nrdVar2.j(4), nrdVar2.j(7), nrdVar2.j(2), nrdVar2.j(0), nrdVar2.j(5), nrdVar2.j(3)};
        } else {
            asdVar.b = new int[7];
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new yn9(new asd(context)) : new yn9(new ThemeActivity.InnerAccentView(context));
    }
}
