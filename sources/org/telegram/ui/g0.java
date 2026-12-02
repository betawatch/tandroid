package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g0 extends tb9 {
    public final Context c;
    public dtb d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cc9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // cc9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // cc9
    public final void f() {
        this.d = this.f.f == 1 ? etb.J : etb.B0();
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        View view = zc9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            dtb dtbVar = this.d;
            ctb ctbVar = (ctb) this.e.get(i);
            innerAccentView.d = dtbVar;
            innerAccentView.e = ctbVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        qtb qtbVar = (qtb) view;
        dtb dtbVar2 = this.d;
        int i2 = qtb.c;
        qtbVar.getClass();
        if (dtbVar2.X >= 8) {
            qtbVar.b = new int[]{dtbVar2.j(6), dtbVar2.j(4), dtbVar2.j(7), dtbVar2.j(2), dtbVar2.j(0), dtbVar2.j(5), dtbVar2.j(3)};
        } else {
            qtbVar.b = new int[7];
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new eb9(new qtb(context)) : new eb9(new ThemeActivity.InnerAccentView(context));
    }
}
