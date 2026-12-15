package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g0 extends cg9 {
    public final Context c;
    public byb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // ig9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // ig9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // ig9
    public final void f() {
        this.d = this.f.f == 1 ? cyb.J : cyb.A0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        View view = eh9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            byb bybVar = this.d;
            ayb aybVar = (ayb) this.e.get(i);
            innerAccentView.d = bybVar;
            innerAccentView.e = aybVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        oyb oybVar = (oyb) view;
        byb bybVar2 = this.d;
        int i2 = oyb.c;
        oybVar.getClass();
        if (bybVar2.X >= 8) {
            oybVar.b = new int[]{bybVar2.j(6), bybVar2.j(4), bybVar2.j(7), bybVar2.j(2), bybVar2.j(0), bybVar2.j(5), bybVar2.j(3)};
        } else {
            oybVar.b = new int[7];
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new nf9(new oyb(context)) : new nf9(new ThemeActivity.InnerAccentView(context));
    }
}
