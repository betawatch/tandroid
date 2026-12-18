// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rq5 extends msc {
    public boolean e;

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        k0();
        return this.fragmentView;
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        b3b b3bVar = (b3b) d3e.h.a();
        a3b a3bVar = (a3b) d3e.i.a();
        arrayList.add(zqc.v(on6.M0(2131749025, null)));
        zqc y = zqc.y(11, on6.M0(2131749024, null));
        y.N(b3bVar == b3b.b);
        arrayList.add(y);
        zqc y2 = zqc.y(10, on6.M0(2131749023, null));
        y2.N(b3bVar == b3b.a);
        arrayList.add(y2);
        arrayList.add(zqc.E(on6.M0(2131749022, null)));
        arrayList.add(zqc.v(on6.M0(2131749018, null)));
        zqc y3 = zqc.y(20, on6.M0(2131749017, null));
        y3.N(a3bVar == a3b.a);
        arrayList.add(y3);
        zqc y4 = zqc.y(21, on6.M0(2131749016, null));
        y4.N(a3bVar == a3b.b);
        arrayList.add(y4);
        arrayList.add(zqc.E(null));
        arrayList.add(zqc.v(on6.M0(2131749021, null)));
        zqc i = zqc.i(30, on6.M0(2131749020, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(zqc.E(on6.M0(2131749019, null)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // msc
    public final CharSequence h0() {
        return on6.M0(2131749015, null);
    }

    @Override // msc
    public final void i0(zqc zqcVar, View view) {
        int i = zqcVar.d;
        if (i == 10 || i == 11) {
            d3e.h.b(i == 10 ? b3b.a : b3b.b);
            k0();
        } else if (i == 20 || i == 21) {
            d3e.i.b(i == 21 ? a3b.b : a3b.a);
            k0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.k3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // msc
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void k0() {
        z2b z2bVar = this.simpleActionBar;
        c3b c3bVar = z2bVar.n;
        if (c3bVar != null) {
            z2bVar.removeView(c3bVar);
            z2bVar.n = null;
            z2bVar.r();
            z2bVar.requestLayout();
        }
        this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
