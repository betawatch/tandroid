// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mn0 extends xjc {
    public gb f;
    public final xt h;
    public final ut n;
    public lva r;
    public lva s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new uz(this, 16));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public mn0(xt xtVar, ut utVar) {
        this.h = xtVar;
        this.n = utVar;
    }

    public static boolean l0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !ss9.s(" ", lowerCase2, lowerCase) && !ss9.s(".", lowerCase2, lowerCase)) {
            String L3 = bm.L3(lowerCase);
            String L32 = bm.L3(lowerCase2);
            if (!L3.startsWith(L32) && !L3.contains(" ".concat(L32)) && !L3.contains(".".concat(L32))) {
                return false;
            }
        }
        return true;
    }

    @Override // xjc
    public final void a0(ArrayList arrayList, vjc vjcVar) {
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
                db7 db7Var = (db7) obj;
                String a = ib.a(db7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    kic M = kic.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = db7Var;
                    M.N(j0(db7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(kic.q(arrayList.size(), 32));
                arrayList.add(kic.q(arrayList.size(), 32));
                arrayList.add(kic.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                db7 db7Var2 = (db7) obj2;
                String a2 = ib.a(db7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = bm.K0(a2, true);
                    d9d b = hb4.c().b(K0);
                    TLRPC.Message message = db7Var2.k;
                    TLRPC.WebPage webPage = (message == null || (messageMedia = message.media) == null) ? null : messageMedia.webpage;
                    String str = (webPage == null || TextUtils.isEmpty(webPage.site_name)) ? (b == null || TextUtils.isEmpty(b.d)) ? null : b.d : webPage.site_name;
                    String str2 = (webPage == null || TextUtils.isEmpty(webPage.title)) ? null : webPage.title;
                    if (l0(K0, this.w) || l0(str, this.w) || l0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        kic M2 = kic.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = db7Var2;
                        M2.n = str3;
                        M2.N(j0(db7Var2));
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
                db7 db7Var3 = (db7) obj3;
                String a3 = ib.a(db7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    kic M3 = kic.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = db7Var3;
                    M3.n = str4;
                    M3.N(j0(db7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(kic.q(arrayList.size(), 32));
                arrayList.add(kic.q(arrayList.size(), 32));
                arrayList.add(kic.q(arrayList.size(), 32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(kic.E(charSequence));
    }

    @Override // xjc
    public final CharSequence b0() {
        return ki6.M0(2131742396, null);
    }

    @Override // xjc
    public final void c0(kic kicVar, View view) {
        if (kicVar.J(eb.class)) {
            if (this.simpleActionBar.M()) {
                h0(kicVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((db7) kicVar.I));
        }
    }

    @Override // xjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        izb.h(gyb.U6, getResourceProvider(), createView);
        this.a.y1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        kva A = this.simpleActionBar.A();
        this.s = A.b(R.id.menu_link, R.drawable.msg_message, null, null, bm.M(54.0f), ki6.M0(2131754873, null));
        A.c(R.id.menu_delete, R.drawable.msg_delete, bm.M(54.0f), ki6.M0(2131751557, null));
        kva D = this.simpleActionBar.D();
        getResourceProvider();
        lva a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new ln0(this);
        this.r = a;
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.r.setContentDescription(ki6.M0(2131745476, null));
        this.a.k(new y(this, (byte) 6));
        zcb zcbVar = new zcb(context, null, 1, null);
        zcbVar.d.setText(ki6.M0(2131742376, null));
        zcbVar.e.setVisibility(8);
        zcbVar.e(false, false);
        zcbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(zcbVar, l3f.c(-1.0f, -1));
        this.a.setEmptyView(zcbVar);
        return this.fragmentView;
    }

    @Override // xjc
    public final boolean d0(kic kicVar, View view) {
        if (!kicVar.J(eb.class)) {
            return false;
        }
        h0(kicVar, view);
        return true;
    }

    public final void g0() {
        this.simpleActionBar.L();
        this.x.clear();
        bm.e0(this.a, new jn0((byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(kic kicVar, View view) {
        fb fbVar = (fb) view;
        db7 db7Var = (db7) kicVar.I;
        boolean j0 = j0(db7Var);
        HashSet hashSet = this.x;
        if (j0) {
            if (db7Var != null) {
                hashSet.remove(Integer.valueOf(db7Var.f1()));
            }
            fbVar.setChecked(false);
        } else {
            if (db7Var != null) {
                hashSet.add(Integer.valueOf(db7Var.f1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.Y(hashSet.size(), this.simpleActionBar.M());
        boolean isEmpty = hashSet.isEmpty();
        eva evaVar = this.simpleActionBar;
        if (isEmpty) {
            evaVar.L();
        } else {
            evaVar.f0();
        }
        bm.S3(this.s, hashSet.size() == 1, true);
    }

    public final void i0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = ilc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        xt xtVar = this.h;
        if (xtVar != null) {
            xtVar.run();
        }
        bm.g3(new kn0(e, intValue, (byte) 0), 80L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(db7 db7Var) {
        if (db7Var != null) {
            return this.x.contains(Integer.valueOf(db7Var.f1()));
        }
        return false;
    }

    public final /* synthetic */ void k0(HashSet hashSet) {
        oj7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, ilc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.L();
        this.a.h3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        eva evaVar = this.simpleActionBar;
        if (evaVar == null || !evaVar.M()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        g0();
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
