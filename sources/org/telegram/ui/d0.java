package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d0 extends jf9 {
    public final Context c;
    public zie d;
    public ArrayList e;
    public final /* synthetic */ ThemeActivity f;

    public d0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // of9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // of9
    public final int d(int i) {
        return i == b() - 1 ? 1 : 0;
    }

    @Override // of9
    public final void f() {
        this.d = this.f.f == 1 ? aje.J : aje.B0();
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        int d = d(i);
        if (d == 0) {
            ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
            zie zieVar = this.d;
            yie yieVar = (yie) this.e.get(i);
            innerAccentView.d = zieVar;
            innerAccentView.e = yieVar;
            innerAccentView.a(false);
            return;
        }
        if (d != 1) {
            return;
        }
        mje mjeVar = (mje) view;
        zie zieVar2 = this.d;
        int i2 = mje.c;
        mjeVar.getClass();
        if (zieVar2.a0 >= 8) {
            mjeVar.b = new int[]{zieVar2.j(6), zieVar2.j(4), zieVar2.j(7), zieVar2.j(2), zieVar2.j(0), zieVar2.j(5), zieVar2.j(3)};
        } else {
            mjeVar.b = new int[7];
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return i != 0 ? new ue9(new mje(context)) : new ue9(new ThemeActivity.InnerAccentView(context));
    }
}
