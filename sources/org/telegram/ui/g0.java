package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g0 extends sb9 {
    public final Context c;
    public btb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bc9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // bc9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // bc9
    public final void f() {
        this.d = this.f.f == 1 ? ctb.J : ctb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        View view = yc9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            btb btbVar = this.d;
            atb atbVar = (atb) this.e.get(i);
            innerAccentView.d = btbVar;
            innerAccentView.e = atbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        otb otbVar = (otb) view;
        btb btbVar2 = this.d;
        int i2 = otb.c;
        otbVar.getClass();
        if (btbVar2.X >= 8) {
            otbVar.b = new int[]{btbVar2.j(6), btbVar2.j(4), btbVar2.j(7), btbVar2.j(2), btbVar2.j(0), btbVar2.j(5), btbVar2.j(3)};
        } else {
            otbVar.b = new int[7];
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new db9(new otb(context)) : new db9(new ThemeActivity.InnerAccentView(context));
    }
}
