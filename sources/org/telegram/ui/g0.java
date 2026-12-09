package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g0 extends gf9 {
    public final Context c;
    public mwb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // mf9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // mf9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // mf9
    public final void f() {
        this.d = this.f.f == 1 ? nwb.J : nwb.C0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            mwb mwbVar = this.d;
            lwb lwbVar = (lwb) this.e.get(i);
            innerAccentView.d = mwbVar;
            innerAccentView.e = lwbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        zwb zwbVar = (zwb) view;
        mwb mwbVar2 = this.d;
        int i2 = zwb.c;
        zwbVar.getClass();
        if (mwbVar2.X >= 8) {
            zwbVar.b = new int[]{mwbVar2.j(6), mwbVar2.j(4), mwbVar2.j(7), mwbVar2.j(2), mwbVar2.j(0), mwbVar2.j(5), mwbVar2.j(3)};
        } else {
            zwbVar.b = new int[7];
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new re9(new zwb(context)) : new re9(new ThemeActivity.InnerAccentView(context));
    }
}
