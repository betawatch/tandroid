package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g0 extends fg9 {
    public final Context c;
    public fyb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // lg9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // lg9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // lg9
    public final void f() {
        this.d = this.f.f == 1 ? gyb.J : gyb.A0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        View view = hh9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            fyb fybVar = this.d;
            eyb eybVar = (eyb) this.e.get(i);
            innerAccentView.d = fybVar;
            innerAccentView.e = eybVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        syb sybVar = (syb) view;
        fyb fybVar2 = this.d;
        int i2 = syb.c;
        sybVar.getClass();
        if (fybVar2.X >= 8) {
            sybVar.b = new int[]{fybVar2.j(6), fybVar2.j(4), fybVar2.j(7), fybVar2.j(2), fybVar2.j(0), fybVar2.j(5), fybVar2.j(3)};
        } else {
            sybVar.b = new int[7];
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new qf9(new syb(context)) : new qf9(new ThemeActivity.InnerAccentView(context));
    }
}
