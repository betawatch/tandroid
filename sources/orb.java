// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class orb extends e implements tw7 {
    public final long a;
    public pmc b;

    public orb(long j) {
        super(null);
        this.a = j;
    }

    public final void Z(ArrayList arrayList, jmc jmcVar) {
        nu0 e = pu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = sh1.b;
            ykc M = ykc.M(sh1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(ykc.p(29));
            arrayList.add(ykc.p(29));
            arrayList.add(ykc.p(29));
        }
    }

    public final void a0(ykc ykcVar) {
        Object obj = ykcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            wh1.K0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(wi6.M0(2131752440, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 19));
        oya oyaVar = new oya(context, null);
        r1c.h(p0c.U6, this.resourceProvider, oyaVar);
        pmc pmcVar = new pmc(this, new bbb(this, (byte) 4), new eea(this, (byte) 28), null);
        this.b = pmcVar;
        oyaVar.addView(pmcVar, o6f.e(-1, -1, xw7.D1));
        this.b.z1();
        this.fragmentView = oyaVar;
        return oyaVar;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pmc pmcVar;
        if (i == xw7.R3 && ((Long) objArr[0]).longValue() == this.a && (pmcVar = this.b) != null && (pmcVar.getAdapter() instanceof jmc)) {
            ((jmc) this.b.getAdapter()).O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        xw7.f(this.currentAccount).n(this, xw7.R3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
