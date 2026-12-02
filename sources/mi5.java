// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mi5 extends sec {
    public boolean e;

    @Override // sec
    public final void Z(ArrayList arrayList, qec qecVar) {
        nqa nqaVar = (nqa) lnd.j.a();
        mqa mqaVar = (mqa) lnd.k.a();
        arrayList.add(hdc.v(ue6.M0(2131749086, null)));
        hdc y = hdc.y(11, ue6.M0(2131749085, null));
        y.M(nqaVar == nqa.b);
        arrayList.add(y);
        hdc y2 = hdc.y(10, ue6.M0(2131749084, null));
        y2.M(nqaVar == nqa.a);
        arrayList.add(y2);
        arrayList.add(hdc.D(ue6.M0(2131749083, null)));
        arrayList.add(hdc.v(ue6.M0(2131749079, null)));
        hdc y3 = hdc.y(20, ue6.M0(2131749078, null));
        y3.M(mqaVar == mqa.a);
        arrayList.add(y3);
        hdc y4 = hdc.y(21, ue6.M0(2131749077, null));
        y4.M(mqaVar == mqa.b);
        arrayList.add(y4);
        arrayList.add(hdc.D(null));
        arrayList.add(hdc.v(ue6.M0(2131749082, null)));
        hdc i = hdc.i(30, ue6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(hdc.D(ue6.M0(2131749080, null)));
    }

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(2131749076, null);
    }

    @Override // sec
    public final void b0(hdc hdcVar, View view) {
        int i = hdcVar.d;
        if (i == 10 || i == 11) {
            lnd.j.b(i == 10 ? nqa.a : nqa.b);
            d0();
        } else if (i == 20 || i == 21) {
            lnd.k.b(i == 21 ? mqa.b : mqa.a);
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

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        lqa lqaVar = this.simpleActionBar;
        oqa oqaVar = lqaVar.n;
        if (oqaVar != null) {
            lqaVar.removeView(oqaVar);
            lqaVar.n = null;
            lqaVar.r();
            lqaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ue6.M0(2131745661, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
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
