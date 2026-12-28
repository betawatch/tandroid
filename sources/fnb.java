// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fnb extends e implements uv7 {
    public final long a;
    public t4f b;

    public fnb(long j) {
        super(null);
        this.a = j;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 21));
        zua zuaVar = new zua(context, null);
        cke.h(aje.U6, this.resourceProvider, zuaVar);
        t4f t4fVar = new t4f(this, new o7b(this, (byte) 4), new saa(this, (byte) 29), null);
        this.b = t4fVar;
        zuaVar.addView(t4fVar, nqh.e(-1, -1, yv7.D1));
        this.b.z1();
        this.fragmentView = zuaVar;
        return zuaVar;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t4f t4fVar;
        if (i == yv7.R3 && ((Long) objArr[0]).longValue() == this.a && (t4fVar = this.b) != null && (t4fVar.getAdapter() instanceof o4f)) {
            ((o4f) this.b.getAdapter()).O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, o4f o4fVar) {
        zu0 e = bv0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = wh1.b;
            d3f M = d3f.M(wh1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(d3f.p(29));
            arrayList.add(d3f.p(29));
            arrayList.add(d3f.p(29));
        }
    }

    public final void i0(d3f d3fVar) {
        Object obj = d3fVar.H;
        if (obj instanceof kqc) {
            ai1.R0(getParentActivity(), this.currentAccount, (kqc) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        yv7.f(this.currentAccount).n(this, yv7.R3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
