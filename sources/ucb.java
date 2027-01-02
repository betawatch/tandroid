// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ucb extends e implements fq7 {
    public final long a;
    public ogf b;

    public ucb(long j) {
        super(null);
        this.a = j;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 26));
        gla glaVar = new gla(context, null);
        fwe.h(eve.U6, this.resourceProvider, glaVar);
        ogf ogfVar = new ogf(this, new kxa(this, (byte) 4), new d4b(this, (byte) 5), null);
        this.b = ogfVar;
        glaVar.addView(ogfVar, f2i.e(-1, -1, jq7.D1));
        this.b.z1();
        this.fragmentView = glaVar;
        return glaVar;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ogf ogfVar;
        if (i == jq7.R3 && ((Long) objArr[0]).longValue() == this.a && (ogfVar = this.b) != null && (ogfVar.getAdapter() instanceof jgf)) {
            ((jgf) this.b.getAdapter()).O(true);
        }
    }

    public final void e0(ArrayList arrayList, jgf jgfVar) {
        lu0 e = nu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = ch1.b;
            zef M = zef.M(ch1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(zef.p(29));
            arrayList.add(zef.p(29));
            arrayList.add(zef.p(29));
        }
    }

    public final void g0(zef zefVar) {
        Object obj = zefVar.H;
        if (obj instanceof zxc) {
            gh1.R0(getParentActivity(), this.currentAccount, (zxc) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        jq7.f(this.currentAccount).n(this, jq7.R3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
