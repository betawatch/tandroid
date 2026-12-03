package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g0 extends lc9 {
    public final Context c;
    public wtb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // sc9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // sc9
    public final void f() {
        this.d = this.f.f == 1 ? xtb.J : xtb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            wtb wtbVar = this.d;
            vtb vtbVar = (vtb) this.e.get(i);
            innerAccentView.d = wtbVar;
            innerAccentView.e = vtbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        jub jubVar = (jub) view;
        wtb wtbVar2 = this.d;
        int i2 = jub.c;
        jubVar.getClass();
        if (wtbVar2.X >= 8) {
            jubVar.b = new int[]{wtbVar2.j(6), wtbVar2.j(4), wtbVar2.j(7), wtbVar2.j(2), wtbVar2.j(0), wtbVar2.j(5), wtbVar2.j(3)};
        } else {
            jubVar.b = new int[7];
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new wb9(new jub(context)) : new wb9(new ThemeActivity.InnerAccentView(context));
    }
}
