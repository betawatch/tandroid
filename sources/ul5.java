// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ul5 extends mjc {
    public boolean e;

    @Override // mjc
    public final void a0(ArrayList arrayList, kjc kjcVar) {
        ava avaVar = (ava) isd.h.a();
        zua zuaVar = (zua) isd.i.a();
        arrayList.add(zhc.v(fi6.M0(2131749061, null)));
        zhc y = zhc.y(11, fi6.M0(2131749060, null));
        y.N(avaVar == ava.b);
        arrayList.add(y);
        zhc y2 = zhc.y(10, fi6.M0(2131749059, null));
        y2.N(avaVar == ava.a);
        arrayList.add(y2);
        arrayList.add(zhc.E(fi6.M0(2131749058, null)));
        arrayList.add(zhc.v(fi6.M0(2131749054, null)));
        zhc y3 = zhc.y(20, fi6.M0(2131749053, null));
        y3.N(zuaVar == zua.a);
        arrayList.add(y3);
        zhc y4 = zhc.y(21, fi6.M0(2131749052, null));
        y4.N(zuaVar == zua.b);
        arrayList.add(y4);
        arrayList.add(zhc.E(null));
        arrayList.add(zhc.v(fi6.M0(2131749057, null)));
        zhc i = zhc.i(30, fi6.M0(2131749056, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(zhc.E(fi6.M0(2131749055, null)));
    }

    @Override // mjc
    public final CharSequence b0() {
        return fi6.M0(2131749051, null);
    }

    @Override // mjc
    public final void c0(zhc zhcVar, View view) {
        int i = zhcVar.d;
        if (i == 10 || i == 11) {
            isd.h.b(i == 10 ? ava.a : ava.b);
            e0();
        } else if (i == 20 || i == 21) {
            isd.i.b(i == 21 ? zua.b : zua.a);
            e0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.h3.O(true);
    }

    @Override // mjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        e0();
        return this.fragmentView;
    }

    @Override // mjc
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    public final void e0() {
        yua yuaVar = this.simpleActionBar;
        bva bvaVar = yuaVar.n;
        if (bvaVar != null) {
            yuaVar.removeView(bvaVar);
            yuaVar.n = null;
            yuaVar.r();
            yuaVar.requestLayout();
        }
        this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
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
