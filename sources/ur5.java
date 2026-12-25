// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ur5 extends ltc {
    public boolean e;

    @Override // ltc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        k0();
        return this.fragmentView;
    }

    @Override // ltc
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        x3b x3bVar = (x3b) n4e.h.a();
        w3b w3bVar = (w3b) n4e.i.a();
        arrayList.add(yrc.v(uo6.M0(2131748982, null)));
        yrc y = yrc.y(11, uo6.M0(2131748981, null));
        y.N(x3bVar == x3b.b);
        arrayList.add(y);
        yrc y2 = yrc.y(10, uo6.M0(2131748980, null));
        y2.N(x3bVar == x3b.a);
        arrayList.add(y2);
        arrayList.add(yrc.E(uo6.M0(2131748979, null)));
        arrayList.add(yrc.v(uo6.M0(2131748975, null)));
        yrc y3 = yrc.y(20, uo6.M0(2131748974, null));
        y3.N(w3bVar == w3b.a);
        arrayList.add(y3);
        yrc y4 = yrc.y(21, uo6.M0(2131748973, null));
        y4.N(w3bVar == w3b.b);
        arrayList.add(y4);
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v(uo6.M0(2131748978, null)));
        yrc i = yrc.i(30, uo6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(yrc.E(uo6.M0(2131748976, null)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // ltc
    public final CharSequence h0() {
        return uo6.M0(2131748972, null);
    }

    @Override // ltc
    public final void i0(yrc yrcVar, View view) {
        int i = yrcVar.d;
        if (i == 10 || i == 11) {
            n4e.h.b(i == 10 ? x3b.a : x3b.b);
            k0();
        } else if (i == 20 || i == 21) {
            n4e.i.b(i == 21 ? w3b.b : w3b.a);
            k0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void k0() {
        v3b v3bVar = this.simpleActionBar;
        y3b y3bVar = v3bVar.n;
        if (y3bVar != null) {
            v3bVar.removeView(y3bVar);
            v3bVar.n = null;
            v3bVar.t();
            v3bVar.requestLayout();
        }
        this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
