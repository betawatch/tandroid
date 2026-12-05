// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qj5 extends chc {
    public boolean e;

    @Override // chc
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        psa psaVar = (psa) aqd.j.a();
        osa osaVar = (osa) aqd.k.a();
        arrayList.add(rfc.v(ag6.M0(2131749086, null)));
        rfc y = rfc.y(11, ag6.M0(2131749085, null));
        y.M(psaVar == psa.b);
        arrayList.add(y);
        rfc y2 = rfc.y(10, ag6.M0(2131749084, null));
        y2.M(psaVar == psa.a);
        arrayList.add(y2);
        arrayList.add(rfc.D(ag6.M0(2131749083, null)));
        arrayList.add(rfc.v(ag6.M0(2131749079, null)));
        rfc y3 = rfc.y(20, ag6.M0(2131749078, null));
        y3.M(osaVar == osa.a);
        arrayList.add(y3);
        rfc y4 = rfc.y(21, ag6.M0(2131749077, null));
        y4.M(osaVar == osa.b);
        arrayList.add(y4);
        arrayList.add(rfc.D(null));
        arrayList.add(rfc.v(ag6.M0(2131749082, null)));
        rfc i = rfc.i(30, ag6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(rfc.D(ag6.M0(2131749080, null)));
    }

    @Override // chc
    public final CharSequence a0() {
        return ag6.M0(2131749076, null);
    }

    @Override // chc
    public final void b0(rfc rfcVar, View view) {
        int i = rfcVar.d;
        if (i == 10 || i == 11) {
            aqd.j.b(i == 10 ? psa.a : psa.b);
            d0();
        } else if (i == 20 || i == 21) {
            aqd.k.b(i == 21 ? osa.b : osa.a);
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

    @Override // chc
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override // chc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        nsa nsaVar = this.simpleActionBar;
        qsa qsaVar = nsaVar.n;
        if (qsaVar != null) {
            nsaVar.removeView(qsaVar);
            nsaVar.n = null;
            nsaVar.r();
            nsaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ag6.M0(2131745618, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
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
