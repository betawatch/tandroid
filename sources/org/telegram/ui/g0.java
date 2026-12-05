package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g0 extends sd9 {
    public final Context c;
    public kvb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // yd9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // yd9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // yd9
    public final void f() {
        this.d = this.f.f == 1 ? lvb.J : lvb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        View view = ue9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            kvb kvbVar = this.d;
            jvb jvbVar = (jvb) this.e.get(i);
            innerAccentView.d = kvbVar;
            innerAccentView.e = jvbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        xvb xvbVar = (xvb) view;
        kvb kvbVar2 = this.d;
        int i2 = xvb.c;
        xvbVar.getClass();
        if (kvbVar2.X >= 8) {
            xvbVar.b = new int[]{kvbVar2.j(6), kvbVar2.j(4), kvbVar2.j(7), kvbVar2.j(2), kvbVar2.j(0), kvbVar2.j(5), kvbVar2.j(3)};
        } else {
            xvbVar.b = new int[7];
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new dd9(new xvb(context)) : new dd9(new ThemeActivity.InnerAccentView(context));
    }
}
