// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nr5 extends mce {
    public boolean e;

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        l0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        q3b q3bVar = (q3b) pnf.h.a();
        p3b p3bVar = (p3b) pnf.i.a();
        arrayList.add(zae.v(oo6.M0(2131748982, null)));
        zae y = zae.y(11, oo6.M0(2131748981, null));
        y.N(q3bVar == q3b.b);
        arrayList.add(y);
        zae y2 = zae.y(10, oo6.M0(2131748980, null));
        y2.N(q3bVar == q3b.a);
        arrayList.add(y2);
        arrayList.add(zae.E(oo6.M0(2131748979, null)));
        arrayList.add(zae.v(oo6.M0(2131748975, null)));
        zae y3 = zae.y(20, oo6.M0(2131748974, null));
        y3.N(p3bVar == p3b.a);
        arrayList.add(y3);
        zae y4 = zae.y(21, oo6.M0(2131748973, null));
        y4.N(p3bVar == p3b.b);
        arrayList.add(y4);
        arrayList.add(zae.E(null));
        arrayList.add(zae.v(oo6.M0(2131748978, null)));
        zae i = zae.i(30, oo6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(zae.E(oo6.M0(2131748976, null)));
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131748972, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        int i = zaeVar.d;
        if (i == 10 || i == 11) {
            pnf.h.b(i == 10 ? q3b.a : q3b.b);
            l0();
        } else if (i == 20 || i == 21) {
            pnf.i.b(i == 21 ? p3b.b : p3b.a);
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

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    public final void l0() {
        o3b o3bVar = this.simpleActionBar;
        r3b r3bVar = o3bVar.n;
        if (r3bVar != null) {
            o3bVar.removeView(r3bVar);
            o3bVar.n = null;
            o3bVar.t();
            o3bVar.requestLayout();
        }
        this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
