// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class km5 extends lmc {
    public boolean e;

    @Override // lmc
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        fxa fxaVar = (fxa) ewd.h.a();
        exa exaVar = (exa) ewd.i.a();
        arrayList.add(ykc.v(wi6.M0(2131749012, null)));
        ykc y = ykc.y(11, wi6.M0(2131749011, null));
        y.N(fxaVar == fxa.b);
        arrayList.add(y);
        ykc y2 = ykc.y(10, wi6.M0(2131749010, null));
        y2.N(fxaVar == fxa.a);
        arrayList.add(y2);
        arrayList.add(ykc.E(wi6.M0(2131749009, null)));
        arrayList.add(ykc.v(wi6.M0(2131749005, null)));
        ykc y3 = ykc.y(20, wi6.M0(2131749004, null));
        y3.N(exaVar == exa.a);
        arrayList.add(y3);
        ykc y4 = ykc.y(21, wi6.M0(2131749003, null));
        y4.N(exaVar == exa.b);
        arrayList.add(y4);
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v(wi6.M0(2131749008, null)));
        ykc i = ykc.i(30, wi6.M0(2131749007, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(ykc.E(wi6.M0(2131749006, null)));
    }

    @Override // lmc
    public final CharSequence a0() {
        return wi6.M0(2131749002, null);
    }

    @Override // lmc
    public final void b0(ykc ykcVar, View view) {
        int i = ykcVar.d;
        if (i == 10 || i == 11) {
            ewd.h.b(i == 10 ? fxa.a : fxa.b);
            d0();
        } else if (i == 20 || i == 21) {
            ewd.i.b(i == 21 ? exa.b : exa.a);
            d0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.g3.O(true);
    }

    @Override // lmc
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override // lmc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        dxa dxaVar = this.simpleActionBar;
        gxa gxaVar = dxaVar.n;
        if (gxaVar != null) {
            dxaVar.removeView(gxaVar);
            dxaVar.n = null;
            dxaVar.r();
            dxaVar.requestLayout();
        }
        this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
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
