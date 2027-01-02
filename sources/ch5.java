// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ch5 extends lgf {
    public boolean e;

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        j0();
        return this.fragmentView;
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        uja ujaVar = (uja) oqg.h.a();
        tja tjaVar = (tja) oqg.i.a();
        arrayList.add(zef.v(md6.M0(2131748982, null)));
        zef y = zef.y(11, md6.M0(2131748981, null));
        y.N(ujaVar == uja.b);
        arrayList.add(y);
        zef y2 = zef.y(10, md6.M0(2131748980, null));
        y2.N(ujaVar == uja.a);
        arrayList.add(y2);
        arrayList.add(zef.E(md6.M0(2131748979, null)));
        arrayList.add(zef.v(md6.M0(2131748975, null)));
        zef y3 = zef.y(20, md6.M0(2131748974, null));
        y3.N(tjaVar == tja.a);
        arrayList.add(y3);
        zef y4 = zef.y(21, md6.M0(2131748973, null));
        y4.N(tjaVar == tja.b);
        arrayList.add(y4);
        arrayList.add(zef.E(null));
        arrayList.add(zef.v(md6.M0(2131748978, null)));
        zef i = zef.i(30, md6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(zef.E(md6.M0(2131748976, null)));
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131748972, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i = zefVar.d;
        if (i == 10 || i == 11) {
            oqg.h.b(i == 10 ? uja.a : uja.b);
            j0();
        } else if (i == 20 || i == 21) {
            oqg.i.b(i == 21 ? tja.b : tja.a);
            j0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.j3.O(true);
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        sja sjaVar = this.simpleActionBar;
        vja vjaVar = sjaVar.n;
        if (vjaVar != null) {
            sjaVar.removeView(vjaVar);
            sjaVar.n = null;
            sjaVar.t();
            sjaVar.requestLayout();
        }
        this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
