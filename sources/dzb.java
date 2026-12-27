// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dzb extends e implements a38 {
    public final long a;
    public cee b;

    public dzb(long j) {
        super(null);
        this.a = j;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 19));
        b6b b6bVar = new b6b(context, null);
        qsd.h(ord.U6, this.resourceProvider, b6bVar);
        cee ceeVar = new cee(this, new sib(this, (byte) 4), new ryb(this, (byte) 1), null);
        this.b = ceeVar;
        b6bVar.addView(ceeVar, tzg.e(-1, -1, e38.D1));
        this.b.z1();
        this.fragmentView = b6bVar;
        return b6bVar;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cee ceeVar;
        if (i == e38.R3 && ((Long) objArr[0]).longValue() == this.a && (ceeVar = this.b) != null && (ceeVar.getAdapter() instanceof wde)) {
            ((wde) this.b.getAdapter()).O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, wde wdeVar) {
        zv0 e = bw0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = hj1.b;
            lce M = lce.M(hj1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(lce.p(29));
            arrayList.add(lce.p(29));
            arrayList.add(lce.p(29));
        }
    }

    public final void i0(lce lceVar) {
        Object obj = lceVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            lj1.R0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        e38.f(this.currentAccount).n(this, e38.R3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
