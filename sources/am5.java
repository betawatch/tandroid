// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class am5 extends q4f {
    public boolean e;

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        l0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // q4f
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        ota otaVar = (ota) kfg.h.a();
        nta ntaVar = (nta) kfg.i.a();
        arrayList.add(d3f.v(ki6.M0(2131748982, null)));
        d3f y = d3f.y(11, ki6.M0(2131748981, null));
        y.N(otaVar == ota.b);
        arrayList.add(y);
        d3f y2 = d3f.y(10, ki6.M0(2131748980, null));
        y2.N(otaVar == ota.a);
        arrayList.add(y2);
        arrayList.add(d3f.E(ki6.M0(2131748979, null)));
        arrayList.add(d3f.v(ki6.M0(2131748975, null)));
        d3f y3 = d3f.y(20, ki6.M0(2131748974, null));
        y3.N(ntaVar == nta.a);
        arrayList.add(y3);
        d3f y4 = d3f.y(21, ki6.M0(2131748973, null));
        y4.N(ntaVar == nta.b);
        arrayList.add(y4);
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v(ki6.M0(2131748978, null)));
        d3f i = d3f.i(30, ki6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(d3f.E(ki6.M0(2131748976, null)));
    }

    @Override // q4f
    public final CharSequence i0() {
        return ki6.M0(2131748972, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // q4f
    public final void j0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        if (i == 10 || i == 11) {
            kfg.h.b(i == 10 ? ota.a : ota.b);
            l0();
        } else if (i == 20 || i == 21) {
            kfg.i.b(i == 21 ? nta.b : nta.a);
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

    @Override // q4f
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void l0() {
        mta mtaVar = this.simpleActionBar;
        pta ptaVar = mtaVar.n;
        if (ptaVar != null) {
            mtaVar.removeView(ptaVar);
            mtaVar.n = null;
            mtaVar.t();
            mtaVar.requestLayout();
        }
        this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
