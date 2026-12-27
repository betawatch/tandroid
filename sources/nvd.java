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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nvd extends e implements m28 {
    public qce a;
    public LinearLayout b;
    public de5 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131743563, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 20));
        v3b a = this.simpleActionBar.E().a(1, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 23);
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        qce qceVar = new qce(this, new thb(this, (byte) 8), new tjd((Object) this, (byte) 6), null);
        this.a = qceVar;
        qceVar.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        this.a.setOnScrollListener(new obb(this, (byte) 7));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(an.M(500.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.getImageReceiver().C1 = false;
        c57.e0(this.currentAccount).g2(vg0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(vg0Var, hyg.t(q28.N1, q28.N1, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131743564, null));
        hrd.X(textView, fqd.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, hyg.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qce qceVar;
        kce kceVar;
        if (i != q28.x3 || (qceVar = this.a) == null || (kceVar = qceVar.j3) == null) {
            return;
        }
        kceVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList, kce kceVar) {
        boolean z = this.d && !TextUtils.isEmpty(this.e);
        ovd b = ovd.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            kceVar.V();
            String M0 = oo6.M0(2131743567, null);
            zae zaeVar = new zae(9);
            zaeVar.d = -1;
            zaeVar.m = M0;
            zaeVar.N(this.h);
            arrayList.add(zaeVar);
            kceVar.U();
            arrayList.add(zae.E(oo6.a0(null, null, 2131743566, b.e(this.n, true))));
        }
        kceVar.V();
        if (!z) {
            arrayList.add(zae.v(oo6.M0(2131743565, null)));
        }
        boolean z2 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            h8c h8cVar = (h8c) arrayList2.get(i);
            CharSequence d = ovd.d(h8cVar, false);
            if (z) {
                String replace = an.N3(h8cVar.name).toLowerCase().replace("/", " ");
                String lowerCase = an.N3(this.e).toLowerCase();
                if (dd9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    d = an.y1(d, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = ovd.f(h8cVar);
            zae zaeVar2 = new zae(10);
            zaeVar2.d = i;
            zaeVar2.m = d;
            zaeVar2.o = f;
            zaeVar2.N(TextUtils.equals(h8cVar.id, this.n));
            zaeVar2.g = !this.h || z;
            arrayList.add(zaeVar2);
            z2 = false;
            i++;
        }
        kceVar.U();
        if (z2) {
            arrayList.add(zae.m(this.b));
        } else {
            arrayList.add(zae.E(null));
        }
    }

    public final void i0(zae zaeVar, View view) {
        if (zaeVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                de5 de5Var = this.c;
                if (de5Var != null) {
                    de5Var.a(str);
                }
            }
            ((cnd) view).setChecked(this.h);
            this.a.j3.O(true);
            return;
        }
        if (view.isEnabled()) {
            ovd b = ovd.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = zaeVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    h8c h8cVar = (h8c) arrayList.get(zaeVar.d);
                    this.h = false;
                    String str2 = h8cVar.id;
                    this.n = str2;
                    de5 de5Var2 = this.c;
                    if (de5Var2 != null) {
                        de5Var2.a(str2);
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
        String c = ovd.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, q28.x3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.x3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
