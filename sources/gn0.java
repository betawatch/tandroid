// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gn0 extends jhc {
    public fb f;
    public final qt h;
    public final nt n;
    public t7 r;
    public t7 s;
    public String w;
    public NumberTextView x;
    public final fb e = new fb(null, this.currentAccount, new k00(this, 15));
    public final HashSet y = new HashSet();
    public final HashSet E = new HashSet();

    public gn0(qt qtVar, nt ntVar) {
        this.h = qtVar;
        this.n = ntVar;
    }

    public static boolean k0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !to9.t(" ", lowerCase2, lowerCase) && !to9.t(".", lowerCase2, lowerCase)) {
            String K3 = ul.K3(lowerCase);
            String K32 = ul.K3(lowerCase2);
            if (!K3.startsWith(K32) && !K3.contains(" ".concat(K32)) && !K3.contains(".".concat(K32))) {
                return false;
            }
        }
        return true;
    }

    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        CharSequence charSequence;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.E;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        fb fbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = fbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                k97 k97Var = (k97) obj;
                String a = hb.a(k97Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = db.b;
                    yfc L = yfc.L(db.class);
                    L.A = 3;
                    L.r = false;
                    L.I = k97Var;
                    L.M(i0(k97Var));
                    arrayList.add(L);
                }
            }
            charSequence = null;
            if (!fbVar.f) {
                arrayList.add(yfc.q(arrayList.size(), 32));
                arrayList.add(yfc.q(arrayList.size(), 32));
                arrayList.add(yfc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = fbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                k97 k97Var2 = (k97) obj2;
                String a2 = hb.a(k97Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = ul.K0(a2, true);
                    k6d b = na4.c().b(K0);
                    TLRPC.Message message = k97Var2.k;
                    TLRPC.WebPage webPage = (message == null || (messageMedia = message.media) == null) ? null : messageMedia.webpage;
                    String str = (webPage == null || TextUtils.isEmpty(webPage.site_name)) ? (b == null || TextUtils.isEmpty(b.d)) ? null : b.d : webPage.site_name;
                    String str2 = (webPage == null || TextUtils.isEmpty(webPage.title)) ? null : webPage.title;
                    if (k0(K0, this.w) || k0(str, this.w) || k0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = db.b;
                        yfc L2 = yfc.L(db.class);
                        L2.A = 3;
                        L2.r = false;
                        L2.I = k97Var2;
                        L2.n = str3;
                        L2.M(i0(k97Var2));
                        arrayList.add(L2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                k97 k97Var3 = (k97) obj3;
                String a3 = hb.a(k97Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = db.b;
                    yfc L3 = yfc.L(db.class);
                    L3.A = 3;
                    L3.r = false;
                    L3.I = k97Var3;
                    L3.n = str4;
                    L3.M(i0(k97Var3));
                    arrayList.add(L3);
                }
            }
            if (!this.f.f) {
                arrayList.add(yfc.q(arrayList.size(), 32));
                arrayList.add(yfc.q(arrayList.size(), 32));
                arrayList.add(yfc.q(arrayList.size(), 32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(yfc.D(charSequence));
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131742439, null);
    }

    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        if (yfcVar.I(db.class)) {
            if (this.actionBar.C()) {
                g0(yfcVar, view);
                return;
            }
            finishFragment();
            this.n.a(hb.a((k97) yfcVar.I));
        }
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        if (!yfcVar.I(db.class)) {
            return false;
        }
        g0(yfcVar, view);
        return true;
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = svb.d6;
        qwb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(svb.x0(null, i, false));
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        a aVar2 = this.actionBar;
        int i2 = svb.G6;
        qwb.l(aVar2, 5, i2, getResourceProvider());
        qwb.l(this.actionBar, 3, svb.z8, getResourceProvider());
        qwb.l(this.actionBar, 1, i2, getResourceProvider());
        qwb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 7));
        s6 u = this.actionBar.u(null);
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(ul.o());
        this.x.setTextColor(getThemedColor(svb.y8));
        this.x.setOnTouchListener(new r8((byte) 16));
        u.addView(this.x, n0f.m(1.0f, 0, -1, 65, 0, 0));
        this.s = u.h(R.id.menu_link, R.drawable.msg_message, ul.M(54.0f), fg6.M0(2131754873, null));
        u.h(R.id.menu_delete, R.drawable.msg_delete, ul.M(54.0f), fg6.M0(2131751556, null));
        t7 b = this.actionBar.x().b(0, R.drawable.outline_header_search, getResourceProvider());
        b.N();
        b.I = new fn0(this);
        this.r = b;
        b.setSearchFieldHint(fg6.M0(2131745509, null));
        this.r.setContentDescription(fg6.M0(2131745509, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        qwb.X(searchField, i2, getResourceProvider());
        qwb.D(searchField, svb.Hj, getResourceProvider());
        qwb.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 6));
        pab pabVar = new pab(context, null, 1, null);
        pabVar.d.setText(fg6.M0(2131742419, null));
        pabVar.e.setVisibility(8);
        pabVar.e(false, false);
        pabVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(pabVar, n0f.c(-1.0f, -1));
        this.a.setEmptyView(pabVar);
        return this.fragmentView;
    }

    public final void g0(yfc yfcVar, View view) {
        eb ebVar = (eb) view;
        k97 k97Var = (k97) yfcVar.I;
        boolean i0 = i0(k97Var);
        HashSet hashSet = this.y;
        if (i0) {
            if (k97Var != null) {
                hashSet.remove(Integer.valueOf(k97Var.f1()));
            }
            ebVar.setChecked(false);
        } else {
            if (k97Var != null) {
                hashSet.add(Integer.valueOf(k97Var.f1()));
            }
            ebVar.setChecked(true);
        }
        this.x.a(hashSet.size(), true);
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
        } else {
            aVar.V(null, null);
        }
        ul.R3(this.s, hashSet.size() == 1, true);
    }

    public final void h0() {
        HashSet hashSet = this.y;
        if (hashSet.size() != 1) {
            return;
        }
        long e = uic.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        qt qtVar = this.h;
        if (qtVar != null) {
            qtVar.run();
        }
        ul.f3(new dn0(e, intValue, (byte) 0), 80L);
    }

    public final boolean i0(k97 k97Var) {
        if (k97Var != null) {
            return this.y.contains(Integer.valueOf(k97Var.f1()));
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return ul.B(getThemedColor(svb.d6)) > 0.721f;
    }

    public final /* synthetic */ void j0(HashSet hashSet) {
        qh7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, uic.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        fb fbVar = this.f;
        if (fbVar != null) {
            fbVar.b(new ArrayList(hashSet));
        }
        this.y.clear();
        this.actionBar.B();
        this.a.h3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e.a();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.e.c();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setActionModeColor(svb.x0(null, svb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(svb.y8));
            }
            t7 t7Var = this.r;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(svb.G6));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
