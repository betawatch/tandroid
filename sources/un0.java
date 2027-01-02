// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class un0 extends lgf {
    public gb f;
    public final ku h;
    public final hu n;
    public zja r;
    public zja s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new lz(this, 17));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public un0(ku kuVar, hu huVar) {
        this.h = kuVar;
        this.n = huVar;
    }

    public static boolean s0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !sr2.A(" ", lowerCase2, lowerCase) && !sr2.A(".", lowerCase2, lowerCase)) {
            String N3 = pm.N3(lowerCase);
            String N32 = pm.N3(lowerCase2);
            if (!N3.startsWith(N32) && !N3.contains(" ".concat(N32)) && !N3.contains(".".concat(N32))) {
                return false;
            }
        }
        return true;
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        fwe.h(eve.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        yja B = this.simpleActionBar.B();
        this.s = B.b(R.id.menu_link, R.drawable.msg_message, null, null, pm.M(54.0f), md6.M0(2131754873, null));
        B.c(R.id.menu_delete, R.drawable.msg_delete, pm.M(54.0f), md6.M0(2131751521, null));
        yja E = this.simpleActionBar.E();
        getResourceProvider();
        zja a = E.a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new tn0(this);
        this.r = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        this.r.setContentDescription(md6.M0(2131745365, null));
        this.a.l(new x(this, (byte) 7));
        r0b r0bVar = new r0b(context, null, 1, null);
        r0bVar.d.setText(md6.M0(2131742166, null));
        r0bVar.e.setVisibility(8);
        r0bVar.e(false, false);
        r0bVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(r0bVar, f2i.c(-1.0f, -1));
        this.a.setEmptyView(r0bVar);
        return this.fragmentView;
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        CharSequence charSequence;
        fec fecVar;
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
                n57 n57Var = (n57) obj;
                String a = ib.a(n57Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    zef M = zef.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = n57Var;
                    M.N(p0(n57Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(zef.q(arrayList.size(), 32));
                arrayList.add(zef.q(arrayList.size(), 32));
                arrayList.add(zef.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                n57 n57Var2 = (n57) obj2;
                String a2 = ib.a(n57Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = pm.L0(a2, true);
                    y6g b = j84.c().b(L0);
                    a9c a9cVar = n57Var2.k;
                    xcd xcdVar = (a9cVar == null || (fecVar = a9cVar.media) == null) ? null : fecVar.webpage;
                    String str = (xcdVar == null || TextUtils.isEmpty(xcdVar.site_name)) ? (b == null || TextUtils.isEmpty(b.d)) ? null : b.d : xcdVar.site_name;
                    String str2 = (xcdVar == null || TextUtils.isEmpty(xcdVar.title)) ? null : xcdVar.title;
                    if (s0(L0, this.w) || s0(str, this.w) || s0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        zef M2 = zef.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = n57Var2;
                        M2.n = str3;
                        M2.N(p0(n57Var2));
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
                n57 n57Var3 = (n57) obj3;
                String a3 = ib.a(n57Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    zef M3 = zef.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = n57Var3;
                    M3.n = str4;
                    M3.N(p0(n57Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(zef.q(arrayList.size(), 32));
                arrayList.add(zef.q(arrayList.size(), 32));
                arrayList.add(zef.q(arrayList.size(), 32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(zef.E(charSequence));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        if (zefVar.J(eb.class)) {
            if (this.simpleActionBar.N()) {
                m0(zefVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((n57) zefVar.I));
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        if (!zefVar.J(eb.class)) {
            return false;
        }
        m0(zefVar, view);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        this.simpleActionBar.M();
        this.x.clear();
        pm.e0(this.a, new rn0((byte) 0));
    }

    public final void m0(zef zefVar, View view) {
        fb fbVar = (fb) view;
        n57 n57Var = (n57) zefVar.I;
        boolean p0 = p0(n57Var);
        HashSet hashSet = this.x;
        if (p0) {
            if (n57Var != null) {
                hashSet.remove(Integer.valueOf(n57Var.j1()));
            }
            fbVar.setChecked(false);
        } else {
            if (n57Var != null) {
                hashSet.add(Integer.valueOf(n57Var.j1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.Z(hashSet.size(), this.simpleActionBar.N());
        boolean isEmpty = hashSet.isEmpty();
        sja sjaVar = this.simpleActionBar;
        if (isEmpty) {
            sjaVar.M();
        } else {
            sjaVar.h0();
        }
        pm.U3(this.s, hashSet.size() == 1, true);
    }

    public final void n0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = yhf.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        ku kuVar = this.h;
        if (kuVar != null) {
            kuVar.run();
        }
        pm.i3(new sn0(e, intValue, (byte) 0), 80L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        sja sjaVar = this.simpleActionBar;
        if (sjaVar == null || !sjaVar.N()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        l0();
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

    public final boolean p0(n57 n57Var) {
        if (n57Var != null) {
            return this.x.contains(Integer.valueOf(n57Var.j1()));
        }
        return false;
    }

    public final /* synthetic */ void r0(HashSet hashSet) {
        rd7.w1(this.currentAccount).X(new ArrayList(hashSet), null, null, yhf.h(this.currentAccount).e(), 0, true, 0);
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
