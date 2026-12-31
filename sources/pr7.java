// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pr7 extends mgf implements ss7 {
    public or7 I;
    public int K;
    public final lh3 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean x;
    public final ArrayList r = new ArrayList();
    public final HashSet s = new HashSet();
    public final HashSet w = new HashSet();
    public final ArrayList y = new ArrayList();
    public final HashSet H = new HashSet();
    public final HashSet J = new HashSet();
    public int L = -1;

    public pr7(lh3 lh3Var) {
        this.e = lh3Var;
    }

    public static kc4 l0(String str) {
        kc4 kc4Var = new kc4("settings_".concat(str), str);
        kc4Var.d = true;
        return kc4Var;
    }

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        nr7 nr7Var = new nr7(this);
        nr7Var.m = false;
        nr7Var.C = true;
        nr7Var.o(t43.h);
        nr7Var.n(350L);
        zaVar.setItemAnimator(nr7Var);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.W3) {
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == ws7.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(ir7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    mf7 mf7Var = (mf7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(mf7Var.a))) {
                        hashSet.add(Integer.valueOf(mf7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = ir7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(ir7.c(this.currentAccount));
                }
            }
            za zaVar2 = this.a;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
            }
        }
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        int i = 0;
        arrayList.add(aff.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(aff.v(rf6.M0(2131747816, null)));
                kc4 l0 = l0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    cjd cjdVar = (cjd) obj;
                    String valueOf = String.valueOf(cjdVar.id);
                    ic4 ic4Var = new ic4(cjdVar.title, valueOf, cjdVar.emoji);
                    ic4Var.d = cjdVar.emoji_document_id;
                    l0.i.add(ic4Var);
                    if (this.s.contains(Integer.valueOf(cjdVar.id))) {
                        l0.j.add(valueOf);
                    }
                }
                l0.k = new lr7(this, (byte) 2);
                arrayList.add(jc4.i(l0));
                arrayList.add(aff.E(rf6.M0(2131747815, null)));
            }
        }
        boolean J3 = getMessagesController().J3();
        boolean z = J3 && ir7.e(this.currentAccount).d;
        if (J3) {
            if (this.I == null) {
                or7 or7Var = new or7(this, getParentActivity(), getResourceProvider());
                this.I = or7Var;
                TextView[] textViewArr = {or7Var.c, or7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(pm.o());
                }
                this.I.setPadding(pm.M(20.0f), pm.M(15.0f), pm.M(21.0f), pm.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = xr7.l(this.currentAccount);
            String I0 = paf.I0(l);
            this.I.a(rf6.M0(2131747809, null).concat(" "), I0 == null ? l : I0, null, new ln6(this, (byte) 6), false, null, null);
            this.I.updateColors();
            arrayList.add(aff.j(10, this.I));
            aff i4 = aff.i(2, rf6.M0(2131747810, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(aff.G(11, pm.M(14.0f)));
        }
        if (z) {
            arrayList.add(aff.v(rf6.M0(2131747793, null)));
            kc4 l02 = l0("languages");
            rq7.o0(l02, this.currentAccount, this.J);
            l02.k = new lr7(this, (byte) 3);
            arrayList.add(jc4.i(l02));
            arrayList.add(aff.G(12, pm.M(14.0f)));
        }
        aff i5 = aff.i(1, rf6.M0(2131747818, null));
        i5.N(ir7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(aff.E(rf6.M0(2131747817, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(aff.v(rf6.M0(2131747823, null)));
            kc4 l03 = l0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                mf7 mf7Var = (mf7) obj2;
                l03.i.add(new ic4(mf7Var.b, String.valueOf(mf7Var.a), null));
                if (this.H.contains(Integer.valueOf(mf7Var.a))) {
                    l03.j.add(String.valueOf(mf7Var.a));
                }
            }
            l03.k = new lr7(this, (byte) 4);
            arrayList.add(jc4.i(l03));
            arrayList.add(aff.E(rf6.M0(2131747822, null)));
        }
        if (this.K > 0) {
            String M0 = rf6.M0(2131747821, null);
            String valueOf2 = String.valueOf(this.K);
            aff affVar = new aff(43);
            affVar.d = 3;
            affVar.m = M0;
            affVar.n = valueOf2;
            arrayList.add(affVar);
            arrayList.add(aff.E(rf6.M0(2131747819, null)));
        }
    }

    @Override // mgf
    public final CharSequence f0() {
        return rf6.M0(2131747824, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mgf
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        if (i == 3) {
            presentFragment(new wq7(new lr7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !ir7.e(i2).a;
            if (!gg7.w1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                gg7.w1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            ir7 e = ir7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else {
            if (i != 2) {
                return;
            }
            boolean z2 = ir7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && ir7.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(ir7.c(this.currentAccount));
                ir7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!gg7.w1(i3).d4.getBoolean("news_tr_answered", false)) {
                gg7.w1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            ir7 e2 = ir7.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        }
        this.f = true;
        this.a.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void k0() {
        this.f = true;
        this.a.j3.O(true);
    }

    public final /* synthetic */ void m0(HashSet hashSet) {
        HashSet hashSet2 = this.J;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        ir7.o(this.currentAccount, hashSet2);
        this.n = true;
        k0();
    }

    public final void n0(String str) {
        if (str.equals(xr7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            b5i.b(this, mc4.S, xr7.l(this.currentAccount), new HashSet(hashSet), null, new lr7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        ir7.o(this.currentAccount, hashSet);
        this.n = true;
        k0();
    }

    public final void o0(String str) {
        int parseInt = Integer.parseInt(str);
        Integer valueOf = Integer.valueOf(parseInt);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf) && hashSet.size() == 1) {
            return;
        }
        if (!hashSet.remove(Integer.valueOf(parseInt))) {
            hashSet.add(Integer.valueOf(parseInt));
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet2.add(Integer.valueOf(((mf7) obj).a));
        }
        ir7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList d = ir7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        final byte b = 0;
        if (arrayList.isEmpty()) {
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            int i = 0;
            while (i < size) {
                Object obj = V0.get(i);
                i++;
                mf7 mf7Var = (mf7) obj;
                if (ir7.i(mf7Var)) {
                    arrayList.add(mf7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(ir7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            mf7 mf7Var2 = (mf7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(mf7Var2.a))) {
                this.H.add(Integer.valueOf(mf7Var2.a));
            }
        }
        HashSet g = ir7.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(ir7.c(this.currentAccount));
        }
        c6e c6eVar = new c6e();
        c6eVar.offset = "";
        final byte b2 = 1;
        c6eVar.limit = 1;
        getConnectionsManager().sendRequest(c6eVar, new RequestDelegate(this) { // from class: jr7
            public final /* synthetic */ pr7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, jxb jxbVar) {
                byte b3 = b2;
                final pr7 pr7Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 1;
                        pm.h3(new Runnable() { // from class: kr7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                TLObject tLObject2 = tLObject;
                                pr7 pr7Var2 = pr7Var;
                                switch (b5) {
                                    case 0:
                                        pr7Var2.q0(tLObject2);
                                        break;
                                    default:
                                        pr7Var2.p0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 0;
                        pm.h3(new Runnable() { // from class: kr7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                pr7 pr7Var2 = pr7Var;
                                switch (b52) {
                                    case 0:
                                        pr7Var2.q0(tLObject2);
                                        break;
                                    default:
                                        pr7Var2.p0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        ajd f = ir7.f(this.currentAccount);
        if (f != null) {
            t0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new ewd((byte) 23), new kx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new d6e(), new RequestDelegate(this) { // from class: jr7
            public final /* synthetic */ pr7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, jxb jxbVar) {
                byte b3 = b;
                final pr7 pr7Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 1;
                        pm.h3(new Runnable() { // from class: kr7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                TLObject tLObject2 = tLObject;
                                pr7 pr7Var2 = pr7Var;
                                switch (b52) {
                                    case 0:
                                        pr7Var2.q0(tLObject2);
                                        break;
                                    default:
                                        pr7Var2.p0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 0;
                        pm.h3(new Runnable() { // from class: kr7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                pr7 pr7Var2 = pr7Var;
                                switch (b52) {
                                    case 0:
                                        pr7Var2.q0(tLObject2);
                                        break;
                                    default:
                                        pr7Var2.p0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        getNotificationCenter().a(this, ws7.R);
        getNotificationCenter().a(this, ws7.W3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        lh3 lh3Var;
        getNotificationCenter().n(this, ws7.R);
        getNotificationCenter().n(this, ws7.W3);
        super.onFragmentDestroy();
        boolean z = this.x;
        HashSet hashSet = this.s;
        boolean z2 = (!z || hashSet.isEmpty() || hashSet.equals(this.w)) ? false : true;
        boolean z3 = this.h;
        boolean z4 = this.f;
        boolean z5 = z4 || z2;
        if (z4 && (lh3Var = this.e) != null) {
            rq7 rq7Var = (rq7) lh3Var.b;
            rq7Var.s0 = null;
            nq7[] nq7VarArr = rq7Var.b;
            rq7Var.g2(nq7VarArr[0]);
            rq7Var.g2(nq7VarArr[1]);
            rq7Var.u0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        mr7 mr7Var = new mr7(new boolean[]{false}, iArr, z5, this.e, z3);
        if (z2) {
            iArr[0] = 2;
            j6e j6eVar = new j6e();
            j6eVar.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(j6eVar, new ue7(i, (Object) j6eVar, (Object) mr7Var, (byte) 11));
        }
        if (z3) {
            iArr[0] = iArr[0] + 1;
            ir7.l(i, mr7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            ir7.k(i, mr7Var);
        }
        mr7Var.a(Boolean.TRUE);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i < 0 || i == this.K) {
            return;
        }
        pm.i3(new uh7((Object) this, i, (byte) 4), i == 0 ? 320L : 0L);
    }

    public final void p0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof ajd) {
            ajd ajdVar = (ajd) tLObject;
            int i = this.currentAccount;
            ir7 e = ir7.e(i);
            e.i = true;
            e.h = ajdVar;
            e.r(i);
            if (!t0(ajdVar) || (zaVar = this.a) == null) {
                return;
            }
            zaVar.j3.O(true);
        }
    }

    public final void q0(TLObject tLObject) {
        if (tLObject instanceof yid) {
            int i = ((yid) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = ir7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.K) {
                this.K = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
            }
        }
    }

    public final void r0() {
        b5i.b(this, this.I.b, xr7.l(this.currentAccount), null, new lr7(this, (byte) 1), null);
    }

    public final void s0(String str) {
        int i = this.currentAccount;
        ir7 e = ir7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        k0();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t0(ajd ajdVar) {
        boolean z;
        HashSet hashSet;
        boolean equals;
        ArrayList j = ir7.j(ajdVar.categories);
        HashSet hashSet2 = new HashSet(ajdVar.selected);
        int size = j.size();
        ArrayList arrayList = this.r;
        if (size == arrayList.size()) {
            for (int i = 0; i < j.size(); i++) {
                cjd cjdVar = (cjd) j.get(i);
                cjd cjdVar2 = (cjd) arrayList.get(i);
                if (cjdVar.id == cjdVar2.id && TextUtils.equals(cjdVar.title, cjdVar2.title) && TextUtils.equals(cjdVar.emoji, cjdVar2.emoji) && cjdVar.emoji_document_id == cjdVar2.emoji_document_id) {
                }
            }
            z = true;
            HashSet hashSet3 = this.s;
            hashSet = this.w;
            equals = hashSet3.equals(hashSet);
            if (!z && this.x && (!equals || hashSet2.equals(hashSet))) {
                return false;
            }
            arrayList.clear();
            arrayList.addAll(j);
            if (equals) {
                hashSet3.clear();
                hashSet3.addAll(hashSet2);
            }
            hashSet.clear();
            hashSet.addAll(hashSet2);
            this.x = true;
            return true;
        }
        z = false;
        HashSet hashSet32 = this.s;
        hashSet = this.w;
        equals = hashSet32.equals(hashSet);
        if (!z) {
        }
        arrayList.clear();
        arrayList.addAll(j);
        if (equals) {
        }
        hashSet.clear();
        hashSet.addAll(hashSet2);
        this.x = true;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
