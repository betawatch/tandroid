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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bn0 extends chc {
    public db f;
    public final lt h;
    public final ht n;
    public s7 r;
    public s7 s;
    public String w;
    public NumberTextView x;
    public final db e = new db(null, this.currentAccount, new f00(this, 15));
    public final HashSet y = new HashSet();
    public final HashSet E = new HashSet();

    public bn0(lt ltVar, ht htVar) {
        this.h = ltVar;
        this.n = htVar;
    }

    public static boolean k0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !io9.s(" ", lowerCase2, lowerCase) && !io9.s(".", lowerCase2, lowerCase)) {
            String K3 = pl.K3(lowerCase);
            String K32 = pl.K3(lowerCase2);
            if (!K3.startsWith(K32) && !K3.contains(" ".concat(K32)) && !K3.contains(".".concat(K32))) {
                return false;
            }
        }
        return true;
    }

    @Override // chc
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        CharSequence charSequence;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.E;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        db dbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = dbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                e97 e97Var = (e97) obj;
                String a = fb.a(e97Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = bb.b;
                    rfc L = rfc.L(bb.class);
                    L.A = 3;
                    L.r = false;
                    L.I = e97Var;
                    L.M(i0(e97Var));
                    arrayList.add(L);
                }
            }
            charSequence = null;
            if (!dbVar.f) {
                arrayList.add(rfc.q(arrayList.size(), 32));
                arrayList.add(rfc.q(arrayList.size(), 32));
                arrayList.add(rfc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = dbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                e97 e97Var2 = (e97) obj2;
                String a2 = fb.a(e97Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = pl.K0(a2, true);
                    d6d b = ja4.c().b(K0);
                    TLRPC.Message message = e97Var2.k;
                    TLRPC.WebPage webPage = (message == null || (messageMedia = message.media) == null) ? null : messageMedia.webpage;
                    String str = (webPage == null || TextUtils.isEmpty(webPage.site_name)) ? (b == null || TextUtils.isEmpty(b.d)) ? null : b.d : webPage.site_name;
                    String str2 = (webPage == null || TextUtils.isEmpty(webPage.title)) ? null : webPage.title;
                    if (k0(K0, this.w) || k0(str, this.w) || k0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = bb.b;
                        rfc L2 = rfc.L(bb.class);
                        L2.A = 3;
                        L2.r = false;
                        L2.I = e97Var2;
                        L2.n = str3;
                        L2.M(i0(e97Var2));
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
                e97 e97Var3 = (e97) obj3;
                String a3 = fb.a(e97Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = bb.b;
                    rfc L3 = rfc.L(bb.class);
                    L3.A = 3;
                    L3.r = false;
                    L3.I = e97Var3;
                    L3.n = str4;
                    L3.M(i0(e97Var3));
                    arrayList.add(L3);
                }
            }
            if (!this.f.f) {
                arrayList.add(rfc.q(arrayList.size(), 32));
                arrayList.add(rfc.q(arrayList.size(), 32));
                arrayList.add(rfc.q(arrayList.size(), 32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(rfc.D(charSequence));
    }

    @Override // chc
    public final CharSequence a0() {
        return ag6.M0(2131742438, null);
    }

    @Override // chc
    public final void b0(rfc rfcVar, View view) {
        if (rfcVar.I(bb.class)) {
            if (this.actionBar.C()) {
                g0(rfcVar, view);
                return;
            }
            finishFragment();
            this.n.a(fb.a((e97) rfcVar.I));
        }
    }

    @Override // chc
    public final boolean c0(rfc rfcVar, View view) {
        if (!rfcVar.I(bb.class)) {
            return false;
        }
        g0(rfcVar, view);
        return true;
    }

    @Override // chc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = lvb.d6;
        jwb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(lvb.w0(null, i, false));
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        a aVar2 = this.actionBar;
        int i2 = lvb.G6;
        jwb.l(aVar2, 5, i2, getResourceProvider());
        jwb.l(this.actionBar, 3, lvb.z8, getResourceProvider());
        jwb.l(this.actionBar, 1, i2, getResourceProvider());
        jwb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 7));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.x = numberTextView;
        numberTextView.setTextSize(18);
        this.x.setTypeface(pl.o());
        this.x.setTextColor(getThemedColor(lvb.y8));
        this.x.setOnTouchListener(new q8((byte) 16));
        t.addView(this.x, j0f.m(1.0f, 0, -1, 65, 0, 0));
        this.s = t.h(R.id.menu_link, R.drawable.msg_message, pl.M(54.0f), ag6.M0(2131754873, null));
        t.h(R.id.menu_delete, R.drawable.msg_delete, pl.M(54.0f), ag6.M0(2131751555, null));
        s7 b = this.actionBar.w().b(0, R.drawable.outline_header_search, getResourceProvider());
        b.N();
        b.I = new an0(this);
        this.r = b;
        b.setSearchFieldHint(ag6.M0(2131745508, null));
        this.r.setContentDescription(ag6.M0(2131745508, null));
        EditTextBoldCursor searchField = this.r.getSearchField();
        jwb.X(searchField, i2, getResourceProvider());
        jwb.D(searchField, lvb.Jj, getResourceProvider());
        jwb.v(searchField, i2, getResourceProvider());
        this.a.j(new y(this, (byte) 6));
        gab gabVar = new gab(context, null, 1, null);
        gabVar.d.setText(ag6.M0(2131742418, null));
        gabVar.e.setVisibility(8);
        gabVar.e(false, false);
        gabVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(gabVar, j0f.c(-1.0f, -1));
        this.a.setEmptyView(gabVar);
        return this.fragmentView;
    }

    public final void g0(rfc rfcVar, View view) {
        cb cbVar = (cb) view;
        e97 e97Var = (e97) rfcVar.I;
        boolean i0 = i0(e97Var);
        HashSet hashSet = this.y;
        if (i0) {
            if (e97Var != null) {
                hashSet.remove(Integer.valueOf(e97Var.f1()));
            }
            cbVar.setChecked(false);
        } else {
            if (e97Var != null) {
                hashSet.add(Integer.valueOf(e97Var.f1()));
            }
            cbVar.setChecked(true);
        }
        this.x.a(hashSet.size(), true);
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
        } else {
            aVar.V(null, null);
        }
        pl.R3(this.s, hashSet.size() == 1, true);
    }

    public final void h0() {
        HashSet hashSet = this.y;
        if (hashSet.size() != 1) {
            return;
        }
        long e = nic.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        lt ltVar = this.h;
        if (ltVar != null) {
            ltVar.run();
        }
        pl.f3(new ym0(e, intValue, (byte) 0), 80L);
    }

    public final boolean i0(e97 e97Var) {
        if (e97Var != null) {
            return this.y.contains(Integer.valueOf(e97Var.f1()));
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return pl.B(getThemedColor(lvb.d6)) > 0.721f;
    }

    public final /* synthetic */ void j0(HashSet hashSet) {
        kh7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, nic.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        db dbVar = this.f;
        if (dbVar != null) {
            dbVar.b(new ArrayList(hashSet));
        }
        this.y.clear();
        this.actionBar.B();
        this.a.g3.O(true);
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
                aVar.setActionModeColor(lvb.w0(null, lvb.d6, false));
            }
            NumberTextView numberTextView = this.x;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(lvb.y8));
            }
            s7 s7Var = this.r;
            if (s7Var == null || s7Var.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(lvb.G6));
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
