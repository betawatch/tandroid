// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gj5 extends mfc {
    public boolean e;

    @Override // mfc
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        cra craVar = (cra) kod.j.a();
        bra braVar = (bra) kod.k.a();
        arrayList.add(bec.v(of6.M0(2131749086, null)));
        bec y = bec.y(11, of6.M0(2131749085, null));
        y.M(craVar == cra.b);
        arrayList.add(y);
        bec y2 = bec.y(10, of6.M0(2131749084, null));
        y2.M(craVar == cra.a);
        arrayList.add(y2);
        arrayList.add(bec.D(of6.M0(2131749083, null)));
        arrayList.add(bec.v(of6.M0(2131749079, null)));
        bec y3 = bec.y(20, of6.M0(2131749078, null));
        y3.M(braVar == bra.a);
        arrayList.add(y3);
        bec y4 = bec.y(21, of6.M0(2131749077, null));
        y4.M(braVar == bra.b);
        arrayList.add(y4);
        arrayList.add(bec.D(null));
        arrayList.add(bec.v(of6.M0(2131749082, null)));
        bec i = bec.i(30, of6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(bec.D(of6.M0(2131749080, null)));
    }

    @Override // mfc
    public final CharSequence a0() {
        return of6.M0(2131749076, null);
    }

    @Override // mfc
    public final void b0(bec becVar, View view) {
        int i = becVar.d;
        if (i == 10 || i == 11) {
            kod.j.b(i == 10 ? cra.a : cra.b);
            d0();
        } else if (i == 20 || i == 21) {
            kod.k.b(i == 21 ? bra.b : bra.a);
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

    @Override // mfc
    public final boolean c0(bec becVar, View view) {
        return false;
    }

    @Override // mfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        ara araVar = this.simpleActionBar;
        dra draVar = araVar.n;
        if (draVar != null) {
            araVar.removeView(draVar);
            araVar.n = null;
            araVar.r();
            araVar.requestLayout();
        }
        this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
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
