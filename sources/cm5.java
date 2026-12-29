// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cm5 extends i8f {
    public boolean e;

    @Override // i8f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        l0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // i8f
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        iva ivaVar = (iva) djg.h.a();
        hva hvaVar = (hva) djg.i.a();
        arrayList.add(v6f.v(fj6.M0(2131748982, null)));
        v6f y = v6f.y(11, fj6.M0(2131748981, null));
        y.N(ivaVar == iva.b);
        arrayList.add(y);
        v6f y2 = v6f.y(10, fj6.M0(2131748980, null));
        y2.N(ivaVar == iva.a);
        arrayList.add(y2);
        arrayList.add(v6f.E(fj6.M0(2131748979, null)));
        arrayList.add(v6f.v(fj6.M0(2131748975, null)));
        v6f y3 = v6f.y(20, fj6.M0(2131748974, null));
        y3.N(hvaVar == hva.a);
        arrayList.add(y3);
        v6f y4 = v6f.y(21, fj6.M0(2131748973, null));
        y4.N(hvaVar == hva.b);
        arrayList.add(y4);
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v(fj6.M0(2131748978, null)));
        v6f i = v6f.i(30, fj6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(v6f.E(fj6.M0(2131748976, null)));
    }

    @Override // i8f
    public final CharSequence i0() {
        return fj6.M0(2131748972, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // i8f
    public final void j0(v6f v6fVar, View view) {
        int i = v6fVar.d;
        if (i == 10 || i == 11) {
            djg.h.b(i == 10 ? iva.a : iva.b);
            l0();
        } else if (i == 20 || i == 21) {
            djg.i.b(i == 21 ? hva.b : hva.a);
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

    @Override // i8f
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void l0() {
        gva gvaVar = this.simpleActionBar;
        jva jvaVar = gvaVar.n;
        if (jvaVar != null) {
            gvaVar.removeView(jvaVar);
            gvaVar.n = null;
            gvaVar.t();
            gvaVar.requestLayout();
        }
        this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
