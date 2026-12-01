// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ni5 extends qec {
    public boolean e;

    @Override // qec
    public final void Y(ArrayList arrayList, oec oecVar) {
        mqa mqaVar = (mqa) knd.j.a();
        lqa lqaVar = (lqa) knd.k.a();
        arrayList.add(fdc.v(ve6.M0(2131749086, null)));
        fdc y = fdc.y(11, ve6.M0(2131749085, null));
        y.M(mqaVar == mqa.b);
        arrayList.add(y);
        fdc y2 = fdc.y(10, ve6.M0(2131749084, null));
        y2.M(mqaVar == mqa.a);
        arrayList.add(y2);
        arrayList.add(fdc.D(ve6.M0(2131749083, null)));
        arrayList.add(fdc.v(ve6.M0(2131749079, null)));
        fdc y3 = fdc.y(20, ve6.M0(2131749078, null));
        y3.M(lqaVar == lqa.a);
        arrayList.add(y3);
        fdc y4 = fdc.y(21, ve6.M0(2131749077, null));
        y4.M(lqaVar == lqa.b);
        arrayList.add(y4);
        arrayList.add(fdc.D(null));
        arrayList.add(fdc.v(ve6.M0(2131749082, null)));
        fdc i = fdc.i(30, ve6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(fdc.D(ve6.M0(2131749080, null)));
    }

    @Override // qec
    public final CharSequence Z() {
        return ve6.M0(2131749076, null);
    }

    @Override // qec
    public final void a0(fdc fdcVar, View view) {
        int i = fdcVar.d;
        if (i == 10 || i == 11) {
            knd.j.b(i == 10 ? mqa.a : mqa.b);
            c0();
        } else if (i == 20 || i == 21) {
            knd.k.b(i == 21 ? lqa.b : lqa.a);
            c0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.g3.O(true);
    }

    @Override // qec
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    public final void c0() {
        kqa kqaVar = this.simpleActionBar;
        nqa nqaVar = kqaVar.n;
        if (nqaVar != null) {
            kqaVar.removeView(nqaVar);
            kqaVar.n = null;
            kqaVar.r();
            kqaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null).a(this.e, false);
    }

    @Override // qec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        c0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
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
