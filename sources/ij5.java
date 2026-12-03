// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ij5 extends nfc {
    public boolean e;

    @Override // nfc
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        dra draVar = (dra) kod.j.a();
        cra craVar = (cra) kod.k.a();
        arrayList.add(cec.v(qf6.M0(2131749086, null)));
        cec y = cec.y(11, qf6.M0(2131749085, null));
        y.M(draVar == dra.b);
        arrayList.add(y);
        cec y2 = cec.y(10, qf6.M0(2131749084, null));
        y2.M(draVar == dra.a);
        arrayList.add(y2);
        arrayList.add(cec.D(qf6.M0(2131749083, null)));
        arrayList.add(cec.v(qf6.M0(2131749079, null)));
        cec y3 = cec.y(20, qf6.M0(2131749078, null));
        y3.M(craVar == cra.a);
        arrayList.add(y3);
        cec y4 = cec.y(21, qf6.M0(2131749077, null));
        y4.M(craVar == cra.b);
        arrayList.add(y4);
        arrayList.add(cec.D(null));
        arrayList.add(cec.v(qf6.M0(2131749082, null)));
        cec i = cec.i(30, qf6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(cec.D(qf6.M0(2131749080, null)));
    }

    @Override // nfc
    public final CharSequence a0() {
        return qf6.M0(2131749076, null);
    }

    @Override // nfc
    public final void b0(cec cecVar, View view) {
        int i = cecVar.d;
        if (i == 10 || i == 11) {
            kod.j.b(i == 10 ? dra.a : dra.b);
            d0();
        } else if (i == 20 || i == 21) {
            kod.k.b(i == 21 ? cra.b : cra.a);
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

    @Override // nfc
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override // nfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        bra braVar = this.simpleActionBar;
        era eraVar = braVar.n;
        if (eraVar != null) {
            braVar.removeView(eraVar);
            braVar.n = null;
            braVar.r();
            braVar.requestLayout();
        }
        this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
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
