// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pr5 extends yde {
    public boolean e;

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        l0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        p4b p4bVar = (p4b) dpf.h.a();
        o4b o4bVar = (o4b) dpf.i.a();
        arrayList.add(lce.v(qo6.M0(2131748982, null)));
        lce y = lce.y(11, qo6.M0(2131748981, null));
        y.N(p4bVar == p4b.b);
        arrayList.add(y);
        lce y2 = lce.y(10, qo6.M0(2131748980, null));
        y2.N(p4bVar == p4b.a);
        arrayList.add(y2);
        arrayList.add(lce.E(qo6.M0(2131748979, null)));
        arrayList.add(lce.v(qo6.M0(2131748975, null)));
        lce y3 = lce.y(20, qo6.M0(2131748974, null));
        y3.N(o4bVar == o4b.a);
        arrayList.add(y3);
        lce y4 = lce.y(21, qo6.M0(2131748973, null));
        y4.N(o4bVar == o4b.b);
        arrayList.add(y4);
        arrayList.add(lce.E(null));
        arrayList.add(lce.v(qo6.M0(2131748978, null)));
        lce i = lce.i(30, qo6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(lce.E(qo6.M0(2131748976, null)));
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(2131748972, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yde
    public final void j0(lce lceVar, View view) {
        int i = lceVar.d;
        if (i == 10 || i == 11) {
            dpf.h.b(i == 10 ? p4b.a : p4b.b);
            l0();
        } else if (i == 20 || i == 21) {
            dpf.i.b(i == 21 ? o4b.b : o4b.a);
            l0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.j3.O(true);
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void l0() {
        n4b n4bVar = this.simpleActionBar;
        q4b q4bVar = n4bVar.n;
        if (q4bVar != null) {
            n4bVar.removeView(q4bVar);
            n4bVar.n = null;
            n4bVar.t();
            n4bVar.requestLayout();
        }
        this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
