// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class cib extends e implements ss7 {
    public final long a;
    public pgf b;

    public cib(long j) {
        super(null);
        this.a = j;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 24));
        cqa cqaVar = new cqa(context, null);
        bwe.h(ave.U6, this.resourceProvider, cqaVar);
        pgf pgfVar = new pgf(this, new j2b(this, (byte) 4), new i9b(this, (byte) 5), null);
        this.b = pgfVar;
        cqaVar.addView(pgfVar, g2i.e(-1, -1, ws7.D1));
        this.b.z1();
        this.fragmentView = cqaVar;
        return cqaVar;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pgf pgfVar;
        if (i == ws7.R3 && ((Long) objArr[0]).longValue() == this.a && (pgfVar = this.b) != null && (pgfVar.getAdapter() instanceof kgf)) {
            ((kgf) this.b.getAdapter()).O(true);
        }
    }

    public final void e0(ArrayList arrayList, kgf kgfVar) {
        ou0 e = qu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = ih1.b;
            aff M = aff.M(ih1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(aff.p(29));
            arrayList.add(aff.p(29));
            arrayList.add(aff.p(29));
        }
    }

    public final void f0(aff affVar) {
        Object obj = affVar.H;
        if (obj instanceof wxc) {
            mh1.R0(getParentActivity(), this.currentAccount, (wxc) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ws7.f(this.currentAccount).n(this, ws7.R3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
