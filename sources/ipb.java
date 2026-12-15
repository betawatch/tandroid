// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ipb extends e implements qv7 {
    public final long a;
    public akc b;

    public ipb(long j) {
        super(null);
        this.a = j;
    }

    public final void a0(ArrayList arrayList, vjc vjcVar) {
        ru0 e = tu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = vh1.b;
            kic M = kic.M(vh1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(kic.p(29));
            arrayList.add(kic.p(29));
            arrayList.add(kic.p(29));
        }
    }

    public final void b0(kic kicVar) {
        Object obj = kicVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            zh1.K0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131752440, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 18));
        pwa pwaVar = new pwa(context, null);
        izb.h(gyb.U6, this.resourceProvider, pwaVar);
        akc akcVar = new akc(this, new i9b(this, (byte) 4), new ppa(this, (byte) 24), null);
        this.b = akcVar;
        pwaVar.addView(akcVar, l3f.e(-1, -1, uv7.D1));
        this.b.y1();
        this.fragmentView = pwaVar;
        return pwaVar;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        akc akcVar;
        if (i == uv7.O3 && ((Long) objArr[0]).longValue() == this.a && (akcVar = this.b) != null && (akcVar.getAdapter() instanceof vjc)) {
            ((vjc) this.b.getAdapter()).O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        uv7.f(this.currentAccount).b(this, uv7.O3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        uv7.f(this.currentAccount).n(this, uv7.O3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
