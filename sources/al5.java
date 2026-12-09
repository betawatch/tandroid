// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class al5 extends dic {
    public boolean e;

    @Override // dic
    public final void Z(ArrayList arrayList, bic bicVar) {
        zta ztaVar = (zta) xqd.i.a();
        yta ytaVar = (yta) xqd.j.a();
        arrayList.add(sgc.v(kh6.M0(2131749078, null)));
        sgc y = sgc.y(11, kh6.M0(2131749077, null));
        y.M(ztaVar == zta.b);
        arrayList.add(y);
        sgc y2 = sgc.y(10, kh6.M0(2131749076, null));
        y2.M(ztaVar == zta.a);
        arrayList.add(y2);
        arrayList.add(sgc.D(kh6.M0(2131749075, null)));
        arrayList.add(sgc.v(kh6.M0(2131749071, null)));
        sgc y3 = sgc.y(20, kh6.M0(2131749070, null));
        y3.M(ytaVar == yta.a);
        arrayList.add(y3);
        sgc y4 = sgc.y(21, kh6.M0(2131749069, null));
        y4.M(ytaVar == yta.b);
        arrayList.add(y4);
        arrayList.add(sgc.D(null));
        arrayList.add(sgc.v(kh6.M0(2131749074, null)));
        sgc i = sgc.i(30, kh6.M0(2131749073, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(sgc.D(kh6.M0(2131749072, null)));
    }

    @Override // dic
    public final CharSequence a0() {
        return kh6.M0(2131749068, null);
    }

    @Override // dic
    public final void b0(sgc sgcVar, View view) {
        int i = sgcVar.d;
        if (i == 10 || i == 11) {
            xqd.i.b(i == 10 ? zta.a : zta.b);
            d0();
        } else if (i == 20 || i == 21) {
            xqd.j.b(i == 21 ? yta.b : yta.a);
            d0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.h3.O(true);
    }

    @Override // dic
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override // dic, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        xta xtaVar = this.simpleActionBar;
        aua auaVar = xtaVar.n;
        if (auaVar != null) {
            xtaVar.removeView(auaVar);
            xtaVar.n = null;
            xtaVar.r();
            xtaVar.requestLayout();
        }
        this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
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
