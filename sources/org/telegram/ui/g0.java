package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g0 extends tn9 {
    public final Context c;
    public c7c d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // zn9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // zn9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // zn9
    public final void f() {
        this.d = this.f.f == 1 ? d7c.J : d7c.B0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        View view = vo9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            c7c c7cVar = this.d;
            b7c b7cVar = (b7c) this.e.get(i);
            innerAccentView.d = c7cVar;
            innerAccentView.e = b7cVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        p7c p7cVar = (p7c) view;
        c7c c7cVar2 = this.d;
        int i2 = p7c.c;
        p7cVar.getClass();
        if (c7cVar2.a0 >= 8) {
            p7cVar.b = new int[]{c7cVar2.j(6), c7cVar2.j(4), c7cVar2.j(7), c7cVar2.j(2), c7cVar2.j(0), c7cVar2.j(5), c7cVar2.j(3)};
        } else {
            p7cVar.b = new int[7];
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new en9(new p7c(context)) : new en9(new ThemeActivity.InnerAccentView(context));
    }
}
