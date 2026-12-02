// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hj5 extends nfc {
    public boolean e;

    @Override // nfc
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        dra draVar = (dra) lod.j.a();
        cra craVar = (cra) lod.k.a();
        arrayList.add(cec.v(pf6.M0(2131749086, null)));
        cec y = cec.y(11, pf6.M0(2131749085, null));
        y.M(draVar == dra.b);
        arrayList.add(y);
        cec y2 = cec.y(10, pf6.M0(2131749084, null));
        y2.M(draVar == dra.a);
        arrayList.add(y2);
        arrayList.add(cec.D(pf6.M0(2131749083, null)));
        arrayList.add(cec.v(pf6.M0(2131749079, null)));
        cec y3 = cec.y(20, pf6.M0(2131749078, null));
        y3.M(craVar == cra.a);
        arrayList.add(y3);
        cec y4 = cec.y(21, pf6.M0(2131749077, null));
        y4.M(craVar == cra.b);
        arrayList.add(y4);
        arrayList.add(cec.D(null));
        arrayList.add(cec.v(pf6.M0(2131749082, null)));
        cec i = cec.i(30, pf6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(cec.D(pf6.M0(2131749080, null)));
    }

    @Override // nfc
    public final CharSequence a0() {
        return pf6.M0(2131749076, null);
    }

    @Override // nfc
    public final void b0(cec cecVar, View view) {
        int i = cecVar.d;
        if (i == 10 || i == 11) {
            lod.j.b(i == 10 ? dra.a : dra.b);
            d0();
        } else if (i == 20 || i == 21) {
            lod.k.b(i == 21 ? cra.b : cra.a);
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
        this.simpleActionBar.B(1, pf6.M0(2131745661, null), null, null).a(this.e, false);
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
