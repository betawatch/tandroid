// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ph5 extends ldc {
    public boolean e;

    @Override // ldc
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        epa epaVar = (epa) gmd.j.a();
        dpa dpaVar = (dpa) gmd.k.a();
        arrayList.add(acc.u(xd6.M0(2131749086, null)));
        acc x = acc.x(11, xd6.M0(2131749085, null));
        x.L(epaVar == epa.b);
        arrayList.add(x);
        acc x2 = acc.x(10, xd6.M0(2131749084, null));
        x2.L(epaVar == epa.a);
        arrayList.add(x2);
        arrayList.add(acc.C(xd6.M0(2131749083, null)));
        arrayList.add(acc.u(xd6.M0(2131749079, null)));
        acc x3 = acc.x(20, xd6.M0(2131749078, null));
        x3.L(dpaVar == dpa.a);
        arrayList.add(x3);
        acc x4 = acc.x(21, xd6.M0(2131749077, null));
        x4.L(dpaVar == dpa.b);
        arrayList.add(x4);
        arrayList.add(acc.C(null));
        arrayList.add(acc.u(xd6.M0(2131749082, null)));
        acc i = acc.i(30, xd6.M0(2131749081, null));
        i.L(this.e);
        arrayList.add(i);
        arrayList.add(acc.C(xd6.M0(2131749080, null)));
    }

    @Override // ldc
    public final CharSequence Z() {
        return xd6.M0(2131749076, null);
    }

    @Override // ldc
    public final void a0(acc accVar, View view) {
        int i = accVar.d;
        if (i == 10 || i == 11) {
            gmd.j.b(i == 10 ? epa.a : epa.b);
            c0();
        } else if (i == 20 || i == 21) {
            gmd.k.b(i == 21 ? dpa.b : dpa.a);
            c0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.g3.O(true);
    }

    @Override // ldc
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    public final void c0() {
        cpa cpaVar = this.simpleActionBar;
        fpa fpaVar = cpaVar.n;
        if (fpaVar != null) {
            cpaVar.removeView(fpaVar);
            cpaVar.n = null;
            cpaVar.l();
            cpaVar.requestLayout();
        }
        this.simpleActionBar.t(xd6.M0(2131745666, null)).a(this.e, false);
    }

    @Override // ldc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        c0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
