// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lg5 extends ecc {
    public boolean e;

    @Override // ecc
    public final void X(ArrayList arrayList, ccc cccVar) {
        xna xnaVar = (xna) mkd.j.a();
        wna wnaVar = (wna) mkd.k.a();
        arrayList.add(tac.u(sc6.M0(2131749086, null)));
        tac x = tac.x(11, sc6.M0(2131749085, null));
        x.L(xnaVar == xna.b);
        arrayList.add(x);
        tac x2 = tac.x(10, sc6.M0(2131749084, null));
        x2.L(xnaVar == xna.a);
        arrayList.add(x2);
        arrayList.add(tac.C(sc6.M0(2131749083, null)));
        arrayList.add(tac.u(sc6.M0(2131749079, null)));
        tac x3 = tac.x(20, sc6.M0(2131749078, null));
        x3.L(wnaVar == wna.a);
        arrayList.add(x3);
        tac x4 = tac.x(21, sc6.M0(2131749077, null));
        x4.L(wnaVar == wna.b);
        arrayList.add(x4);
        arrayList.add(tac.C(null));
        arrayList.add(tac.u(sc6.M0(2131749082, null)));
        tac i = tac.i(30, sc6.M0(2131749081, null));
        i.L(this.e);
        arrayList.add(i);
        arrayList.add(tac.C(sc6.M0(2131749080, null)));
    }

    @Override // ecc
    public final CharSequence Y() {
        return sc6.M0(2131749076, null);
    }

    @Override // ecc
    public final void Z(tac tacVar, View view) {
        int i = tacVar.d;
        if (i == 10 || i == 11) {
            mkd.j.b(i == 10 ? xna.a : xna.b);
            b0();
        } else if (i == 20 || i == 21) {
            mkd.k.b(i == 21 ? wna.b : wna.a);
            b0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.g3.O(true);
    }

    @Override // ecc
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    public final void b0() {
        vna vnaVar = this.simpleActionBar;
        yna ynaVar = vnaVar.n;
        if (ynaVar != null) {
            vnaVar.removeView(ynaVar);
            vnaVar.n = null;
            vnaVar.l();
            vnaVar.requestLayout();
        }
        this.simpleActionBar.u(sc6.M0(2131745666, null)).a(this.e, false);
    }

    @Override // ecc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        b0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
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
