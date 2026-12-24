package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g0 extends ai9 {
    public final Context c;
    public o0c d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // gi9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // gi9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // gi9
    public final void f() {
        this.d = this.f.f == 1 ? p0c.J : p0c.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        View view = cj9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            o0c o0cVar = this.d;
            n0c n0cVar = (n0c) this.e.get(i);
            innerAccentView.d = o0cVar;
            innerAccentView.e = n0cVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        b1c b1cVar = (b1c) view;
        o0c o0cVar2 = this.d;
        int i2 = b1c.c;
        b1cVar.getClass();
        if (o0cVar2.X >= 8) {
            b1cVar.b = new int[]{o0cVar2.j(6), o0cVar2.j(4), o0cVar2.j(7), o0cVar2.j(2), o0cVar2.j(0), o0cVar2.j(5), o0cVar2.j(3)};
        } else {
            b1cVar.b = new int[7];
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new lh9(new b1c(context)) : new lh9(new ThemeActivity.InnerAccentView(context));
    }
}
