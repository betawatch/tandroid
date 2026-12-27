// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class axd extends e implements a38 {
    public cee a;
    public LinearLayout b;
    public ee5 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131743563, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 21));
        u4b a = this.simpleActionBar.E().a(1, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 23);
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        byte b = 8;
        cee ceeVar = new cee(this, new sib(this, b), new ryb(this, b), null);
        this.a = ceeVar;
        ceeVar.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        this.a.setOnScrollListener(new ncb(this, (byte) 7));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(an.M(500.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.getImageReceiver().C1 = false;
        q57.e0(this.currentAccount).g2(vg0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(vg0Var, tzg.t(e38.N1, e38.N1, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131743564, null));
        qsd.X(textView, ord.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, tzg.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cee ceeVar;
        wde wdeVar;
        if (i != e38.x3 || (ceeVar = this.a) == null || (wdeVar = ceeVar.j3) == null) {
            return;
        }
        wdeVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList, wde wdeVar) {
        boolean z = this.d && !TextUtils.isEmpty(this.e);
        bxd b = bxd.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            wdeVar.V();
            String M0 = qo6.M0(2131743567, null);
            lce lceVar = new lce(9);
            lceVar.d = -1;
            lceVar.m = M0;
            lceVar.N(this.h);
            arrayList.add(lceVar);
            wdeVar.U();
            arrayList.add(lce.E(qo6.a0(null, null, 2131743566, b.e(this.n, true))));
        }
        wdeVar.V();
        if (!z) {
            arrayList.add(lce.v(qo6.M0(2131743565, null)));
        }
        boolean z2 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            p9c p9cVar = (p9c) arrayList2.get(i);
            CharSequence d = bxd.d(p9cVar, false);
            if (z) {
                String replace = an.N3(p9cVar.name).toLowerCase().replace("/", " ");
                String lowerCase = an.N3(this.e).toLowerCase();
                if (de9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    d = an.y1(d, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = bxd.f(p9cVar);
            lce lceVar2 = new lce(10);
            lceVar2.d = i;
            lceVar2.m = d;
            lceVar2.o = f;
            lceVar2.N(TextUtils.equals(p9cVar.id, this.n));
            lceVar2.g = !this.h || z;
            arrayList.add(lceVar2);
            z2 = false;
            i++;
        }
        wdeVar.U();
        if (z2) {
            arrayList.add(lce.m(this.b));
        } else {
            arrayList.add(lce.E(null));
        }
    }

    public final void i0(lce lceVar, View view) {
        if (lceVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                ee5 ee5Var = this.c;
                if (ee5Var != null) {
                    ee5Var.a(str);
                }
            }
            ((lod) view).setChecked(this.h);
            this.a.j3.O(true);
            return;
        }
        if (view.isEnabled()) {
            bxd b = bxd.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = lceVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    p9c p9cVar = (p9c) arrayList.get(lceVar.d);
                    this.h = false;
                    String str2 = p9cVar.id;
                    this.n = str2;
                    ee5 ee5Var2 = this.c;
                    if (ee5Var2 != null) {
                        ee5Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.y(true);
                    }
                    this.a.j3.O(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String c = bxd.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, e38.x3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.x3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
