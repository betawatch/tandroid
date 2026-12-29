package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d0 extends bh9 {
    public final Context c;
    public xle d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public d0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // gh9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // gh9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // gh9
    public final void f() {
        this.d = this.f.f == 1 ? yle.J : yle.B0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            xle xleVar = this.d;
            wle wleVar = (wle) this.e.get(i);
            innerAccentView.d = xleVar;
            innerAccentView.e = wleVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        kme kmeVar = (kme) view;
        xle xleVar2 = this.d;
        int i2 = kme.c;
        kmeVar.getClass();
        if (xleVar2.a0 >= 8) {
            kmeVar.b = new int[]{xleVar2.j(6), xleVar2.j(4), xleVar2.j(7), xleVar2.j(2), xleVar2.j(0), xleVar2.j(5), xleVar2.j(3)};
        } else {
            kmeVar.b = new int[7];
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new mg9(new kme(context)) : new mg9(new ThemeActivity.InnerAccentView(context));
    }
}
