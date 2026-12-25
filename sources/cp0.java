// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cp0 extends ltc {
    public gb f;
    public final zu h;
    public final wu n;
    public c4b r;
    public c4b s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new h00(this, 17));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public cp0(zu zuVar, wu wuVar) {
        this.h = zuVar;
        this.n = wuVar;
    }

    public static boolean r0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !hd9.s(" ", lowerCase2, lowerCase) && !hd9.s(".", lowerCase2, lowerCase)) {
            String M3 = cn.M3(lowerCase);
            String M32 = cn.M3(lowerCase2);
            if (!M3.startsWith(M32) && !M3.contains(" ".concat(M32)) && !M3.contains(".".concat(M32))) {
                return false;
            }
        }
        return true;
    }

    @Override // ltc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        f8c.h(d7c.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        b4b C = this.simpleActionBar.C();
        this.s = C.b(R.id.menu_link, R.drawable.msg_message, null, null, cn.M(54.0f), uo6.M0(2131754873, null));
        C.c(R.id.menu_delete, R.drawable.msg_delete, cn.M(54.0f), uo6.M0(2131751521, null));
        b4b F = this.simpleActionBar.F();
        getResourceProvider();
        c4b a = F.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new bp0(this);
        this.r = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.r.setContentDescription(uo6.M0(2131745398, null));
        this.a.l(new x(this, (byte) 7));
        plb plbVar = new plb(context, null, 1, null);
        plbVar.d.setText(uo6.M0(2131742265, null));
        plbVar.e.setVisibility(8);
        plbVar.e(false, false);
        plbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(plbVar, eff.c(-1.0f, -1));
        this.a.setEmptyView(plbVar);
        return this.fragmentView;
    }

    @Override // ltc
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        CharSequence charSequence;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.y;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        gb gbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = gbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                qh7 qh7Var = (qh7) obj;
                String a = ib.a(qh7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    yrc M = yrc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = qh7Var;
                    M.N(p0(qh7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(yrc.q(arrayList.size(), 32));
                arrayList.add(yrc.q(arrayList.size(), 32));
                arrayList.add(yrc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                qh7 qh7Var2 = (qh7) obj2;
                String a2 = ib.a(qh7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = cn.L0(a2, true);
                    qkd b = wf4.c().b(L0);
                    TLRPC.Message message = qh7Var2.k;
                    TLRPC.WebPage webPage = (message == null || (messageMedia = message.media) == null) ? null : messageMedia.webpage;
                    String str = (webPage == null || TextUtils.isEmpty(webPage.site_name)) ? (b == null || TextUtils.isEmpty(b.d)) ? null : b.d : webPage.site_name;
                    String str2 = (webPage == null || TextUtils.isEmpty(webPage.title)) ? null : webPage.title;
                    if (r0(L0, this.w) || r0(str, this.w) || r0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        yrc M2 = yrc.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = qh7Var2;
                        M2.n = str3;
                        M2.N(p0(qh7Var2));
                        arrayList.add(M2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                qh7 qh7Var3 = (qh7) obj3;
                String a3 = ib.a(qh7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    yrc M3 = yrc.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = qh7Var3;
                    M3.n = str4;
                    M3.N(p0(qh7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(yrc.q(arrayList.size(), 32));
                arrayList.add(yrc.q(arrayList.size(), 32));
                arrayList.add(yrc.q(arrayList.size(), 32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(yrc.E(charSequence));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // ltc
    public final void i0(yrc yrcVar, View view) {
        if (yrcVar.J(eb.class)) {
            if (this.simpleActionBar.N()) {
                n0(yrcVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((qh7) yrcVar.I));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
        if (!yrcVar.J(eb.class)) {
            return false;
        }
        n0(yrcVar, view);
        return true;
    }

    public final void m0() {
        this.simpleActionBar.M();
        this.x.clear();
        cn.e0(this.a, new zo0((byte) 0));
    }

    public final void n0(yrc yrcVar, View view) {
        fb fbVar = (fb) view;
        qh7 qh7Var = (qh7) yrcVar.I;
        boolean p0 = p0(qh7Var);
        HashSet hashSet = this.x;
        if (p0) {
            if (qh7Var != null) {
                hashSet.remove(Integer.valueOf(qh7Var.i1()));
            }
            fbVar.setChecked(false);
        } else {
            if (qh7Var != null) {
                hashSet.add(Integer.valueOf(qh7Var.i1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.Z(hashSet.size(), this.simpleActionBar.N());
        boolean isEmpty = hashSet.isEmpty();
        v3b v3bVar = this.simpleActionBar;
        if (isEmpty) {
            v3bVar.M();
        } else {
            v3bVar.g0();
        }
        cn.T3(this.s, hashSet.size() == 1, true);
    }

    public final void o0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = yuc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        zu zuVar = this.h;
        if (zuVar != null) {
            zuVar.run();
        }
        cn.h3(new ap0(e, intValue, (byte) 0), 80L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar == null || !v3bVar.N()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        m0();
        return false;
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

    public final boolean p0(qh7 qh7Var) {
        if (qh7Var != null) {
            return this.x.contains(Integer.valueOf(qh7Var.i1()));
        }
        return false;
    }

    public final /* synthetic */ void q0(HashSet hashSet) {
        cq7.w1(this.currentAccount).X(new ArrayList(hashSet), null, null, yuc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.M();
        this.a.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
