// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class cpb extends e implements nv7 {
    public final long a;
    public wjc b;

    public cpb(long j) {
        super(null);
        this.a = j;
    }

    public final void a0(ArrayList arrayList, rjc rjcVar) {
        ru0 e = tu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = vh1.b;
            gic M = gic.M(vh1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(gic.p(29));
            arrayList.add(gic.p(29));
            arrayList.add(gic.p(29));
        }
    }

    public final void b0(gic gicVar) {
        Object obj = gicVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            zh1.K0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131752440, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 18));
        mwa mwaVar = new mwa(context, null);
        ezb.h(cyb.U6, this.resourceProvider, mwaVar);
        wjc wjcVar = new wjc(this, new f9b(this, (byte) 4), new mpa(this, (byte) 24), null);
        this.b = wjcVar;
        mwaVar.addView(wjcVar, h3f.e(-1, -1, rv7.D1));
        this.b.y1();
        this.fragmentView = mwaVar;
        return mwaVar;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wjc wjcVar;
        if (i == rv7.O3 && ((Long) objArr[0]).longValue() == this.a && (wjcVar = this.b) != null && (wjcVar.getAdapter() instanceof rjc)) {
            ((rjc) this.b.getAdapter()).O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.O3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        rv7.f(this.currentAccount).n(this, rv7.O3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
