package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g0 extends an9 {
    public final Context c;
    public i6c d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override // gn9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // gn9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // gn9
    public final void f() {
        this.d = this.f.f == 1 ? j6c.J : j6c.A0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        View view = co9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            i6c i6cVar = this.d;
            h6c h6cVar = (h6c) this.e.get(i);
            innerAccentView.d = i6cVar;
            innerAccentView.e = h6cVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        w6c w6cVar = (w6c) view;
        i6c i6cVar2 = this.d;
        int i2 = w6c.c;
        w6cVar.getClass();
        if (i6cVar2.a0 >= 8) {
            w6cVar.b = new int[]{i6cVar2.j(6), i6cVar2.j(4), i6cVar2.j(7), i6cVar2.j(2), i6cVar2.j(0), i6cVar2.j(5), i6cVar2.j(3)};
        } else {
            w6cVar.b = new int[7];
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new lm9(new w6c(context)) : new lm9(new ThemeActivity.InnerAccentView(context));
    }
}
