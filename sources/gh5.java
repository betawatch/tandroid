// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gh5 extends pcc {
    public boolean e;

    @Override // pcc
    public final void Z(ArrayList arrayList, ncc nccVar) {
        goa goaVar = (goa) zkd.j.a();
        foa foaVar = (foa) zkd.k.a();
        arrayList.add(ebc.u(nd6.M0(2131749062, null)));
        ebc x = ebc.x(11, nd6.M0(2131749061, null));
        x.L(goaVar == goa.b);
        arrayList.add(x);
        ebc x2 = ebc.x(10, nd6.M0(2131749060, null));
        x2.L(goaVar == goa.a);
        arrayList.add(x2);
        arrayList.add(ebc.C(nd6.M0(2131749059, null)));
        arrayList.add(ebc.u(nd6.M0(2131749055, null)));
        ebc x3 = ebc.x(20, nd6.M0(2131749054, null));
        x3.L(foaVar == foa.a);
        arrayList.add(x3);
        ebc x4 = ebc.x(21, nd6.M0(2131749053, null));
        x4.L(foaVar == foa.b);
        arrayList.add(x4);
        arrayList.add(ebc.C(null));
        arrayList.add(ebc.u(nd6.M0(2131749058, null)));
        ebc i = ebc.i(30, nd6.M0(2131749057, null));
        i.L(this.e);
        arrayList.add(i);
        arrayList.add(ebc.C(nd6.M0(2131749056, null)));
    }

    @Override // pcc
    public final CharSequence a0() {
        return nd6.M0(2131749052, null);
    }

    @Override // pcc
    public final void b0(ebc ebcVar, View view) {
        int i = ebcVar.d;
        if (i == 10 || i == 11) {
            zkd.j.b(i == 10 ? goa.a : goa.b);
            d0();
        } else if (i == 20 || i == 21) {
            zkd.k.b(i == 21 ? foa.b : foa.a);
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

    @Override // pcc
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override // pcc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        eoa eoaVar = this.simpleActionBar;
        hoa hoaVar = eoaVar.n;
        if (hoaVar != null) {
            eoaVar.removeView(hoaVar);
            eoaVar.n = null;
            eoaVar.m();
            eoaVar.requestLayout();
        }
        this.simpleActionBar.u(nd6.M0(2131745642, null)).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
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
