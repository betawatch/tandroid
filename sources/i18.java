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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i18 extends mce implements m28 {
    public h18 I;
    public int K;
    public final al3 e;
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

    public i18(al3 al3Var) {
        this.e = al3Var;
    }

    public static ci4 m0(String str) {
        ci4 ci4Var = new ci4("settings_".concat(str), str);
        ci4Var.d = true;
        return ci4Var;
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        g18 g18Var = new g18(this);
        g18Var.m = false;
        g18Var.C = true;
        g18Var.o(c93.h);
        g18Var.n(350L);
        zaVar.setItemAnimator(g18Var);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.W3) {
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == q28.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(b18.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    cp7 cp7Var = (cp7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(cp7Var.a))) {
                        hashSet.add(Integer.valueOf(cp7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = b18.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(b18.c(this.currentAccount));
                }
            }
            za zaVar2 = this.a;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        int i = 0;
        arrayList.add(zae.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(zae.v(oo6.M0(2131747849, null)));
                ci4 m0 = m0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    ai4 ai4Var = new ai4(interestCategory.title, valueOf, interestCategory.emoji);
                    ai4Var.d = interestCategory.emoji_document_id;
                    m0.i.add(ai4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        m0.j.add(valueOf);
                    }
                }
                m0.k = new e18(this, (byte) 2);
                arrayList.add(bi4.i(m0));
                arrayList.add(zae.E(oo6.M0(2131747848, null)));
            }
        }
        boolean L3 = getMessagesController().L3();
        boolean z = L3 && b18.e(this.currentAccount).d;
        if (L3) {
            if (this.I == null) {
                h18 h18Var = new h18(this, getParentActivity(), getResourceProvider());
                this.I = h18Var;
                TextView[] textViewArr = {h18Var.c, h18Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(an.o());
                }
                this.I.setPadding(an.M(20.0f), an.M(15.0f), an.M(21.0f), an.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = q18.l(this.currentAccount);
            String H0 = o6e.H0(l);
            this.I.a(oo6.M0(2131747842, null).concat(" "), H0 == null ? l : H0, null, new nw6(this, (byte) 6), false, null, null);
            this.I.updateColors();
            arrayList.add(zae.j(10, this.I));
            zae i4 = zae.i(2, oo6.M0(2131747843, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(zae.G(11, an.M(14.0f)));
        }
        if (z) {
            arrayList.add(zae.v(oo6.M0(2131747826, null)));
            ci4 m02 = m0("languages");
            k08.p0(m02, this.currentAccount, this.J);
            m02.k = new e18(this, (byte) 3);
            arrayList.add(bi4.i(m02));
            arrayList.add(zae.G(12, an.M(14.0f)));
        }
        zae i5 = zae.i(1, oo6.M0(2131747851, null));
        i5.N(b18.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(zae.E(oo6.M0(2131747850, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(zae.v(oo6.M0(2131747856, null)));
            ci4 m03 = m0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                cp7 cp7Var = (cp7) obj2;
                m03.i.add(new ai4(cp7Var.b, String.valueOf(cp7Var.a), null));
                if (this.H.contains(Integer.valueOf(cp7Var.a))) {
                    m03.j.add(String.valueOf(cp7Var.a));
                }
            }
            m03.k = new e18(this, (byte) 4);
            arrayList.add(bi4.i(m03));
            arrayList.add(zae.E(oo6.M0(2131747855, null)));
        }
        if (this.K > 0) {
            String M0 = oo6.M0(2131747854, null);
            String valueOf2 = String.valueOf(this.K);
            zae zaeVar = new zae(43);
            zaeVar.d = 3;
            zaeVar.m = M0;
            zaeVar.n = valueOf2;
            arrayList.add(zaeVar);
            arrayList.add(zae.E(oo6.M0(2131747852, null)));
        }
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131747857, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        int i = zaeVar.d;
        if (i == 3) {
            presentFragment(new q08(new e18(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !b18.e(i2).a;
            if (!wp7.w1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                wp7.w1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            b18 e = b18.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else {
            if (i != 2) {
                return;
            }
            boolean z2 = b18.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && b18.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(b18.c(this.currentAccount));
                b18.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!wp7.w1(i3).d4.getBoolean("news_tr_answered", false)) {
                wp7.w1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            b18 e2 = b18.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        }
        this.f = true;
        this.a.j3.O(true);
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    public final void l0() {
        this.f = true;
        this.a.j3.O(true);
    }

    public final /* synthetic */ void n0(HashSet hashSet) {
        HashSet hashSet2 = this.J;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        b18.o(this.currentAccount, hashSet2);
        this.n = true;
        l0();
    }

    public final void o0(String str) {
        if (str.equals(q18.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            x0h.b(this, ei4.S, q18.l(this.currentAccount), new HashSet(hashSet), null, new e18(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        b18.o(this.currentAccount, hashSet);
        this.n = true;
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList d = b18.d(this.currentAccount);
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
                cp7 cp7Var = (cp7) obj;
                if (b18.i(cp7Var)) {
                    arrayList.add(cp7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(b18.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            cp7 cp7Var2 = (cp7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(cp7Var2.a))) {
                this.H.add(Integer.valueOf(cp7Var2.a));
            }
        }
        HashSet g = b18.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(b18.c(this.currentAccount));
        }
        u0d u0dVar = new u0d();
        u0dVar.offset = "";
        final byte b2 = 1;
        u0dVar.limit = 1;
        getConnectionsManager().sendRequest(u0dVar, new RequestDelegate(this) { // from class: c18
            public final /* synthetic */ i18 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final i18 i18Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        an.h3(new Runnable() { // from class: d18
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                TLObject tLObject2 = tLObject;
                                i18 i18Var2 = i18Var;
                                switch (b5) {
                                    case 0:
                                        i18Var2.q0(tLObject2);
                                        break;
                                    default:
                                        i18Var2.r0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        an.h3(new Runnable() { // from class: d18
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                i18 i18Var2 = i18Var;
                                switch (b52) {
                                    case 0:
                                        i18Var2.q0(tLObject2);
                                        break;
                                    default:
                                        i18Var2.r0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        TL_feed.TL_interestCategories f = b18.f(this.currentAccount);
        if (f != null) {
            u0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new sqc((byte) 16), new vy0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new v0d(), new RequestDelegate(this) { // from class: c18
            public final /* synthetic */ i18 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b;
                final i18 i18Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        an.h3(new Runnable() { // from class: d18
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                TLObject tLObject2 = tLObject;
                                i18 i18Var2 = i18Var;
                                switch (b52) {
                                    case 0:
                                        i18Var2.q0(tLObject2);
                                        break;
                                    default:
                                        i18Var2.r0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        an.h3(new Runnable() { // from class: d18
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                i18 i18Var2 = i18Var;
                                switch (b52) {
                                    case 0:
                                        i18Var2.q0(tLObject2);
                                        break;
                                    default:
                                        i18Var2.r0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        getNotificationCenter().a(this, q28.R);
        getNotificationCenter().a(this, q28.W3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        al3 al3Var;
        getNotificationCenter().n(this, q28.R);
        getNotificationCenter().n(this, q28.W3);
        super.onFragmentDestroy();
        boolean z = this.x;
        HashSet hashSet = this.s;
        boolean z2 = (!z || hashSet.isEmpty() || hashSet.equals(this.w)) ? false : true;
        boolean z3 = this.h;
        boolean z4 = this.f;
        boolean z5 = z4 || z2;
        if (z4 && (al3Var = this.e) != null) {
            k08 k08Var = (k08) al3Var.b;
            k08Var.s0 = null;
            g08[] g08VarArr = k08Var.b;
            k08Var.g2(g08VarArr[0]);
            k08Var.g2(g08VarArr[1]);
            k08Var.v0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        f18 f18Var = new f18(new boolean[]{false}, iArr, z5, this.e, z3);
        if (z2) {
            iArr[0] = 2;
            b1d b1dVar = new b1d();
            b1dVar.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(b1dVar, new io7(i, (Object) b1dVar, (Object) f18Var, (byte) 11));
        }
        if (z3) {
            iArr[0] = iArr[0] + 1;
            b18.l(i, f18Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            b18.k(i, f18Var);
        }
        f18Var.a(Boolean.TRUE);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i < 0 || i == this.K) {
            return;
        }
        an.i3(new jr7((Object) this, i, (byte) 4), i == 0 ? 320L : 0L);
    }

    public final void p0(String str) {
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
            hashSet2.add(Integer.valueOf(((cp7) obj).a));
        }
        b18.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        l0();
    }

    public final void q0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            b18 e = b18.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (!u0(tL_interestCategories) || (zaVar = this.a) == null) {
                return;
            }
            zaVar.j3.O(true);
        }
    }

    public final void r0(TLObject tLObject) {
        if (tLObject instanceof pic) {
            int i = ((pic) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = b18.e(i2).g;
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

    public final void s0() {
        x0h.b(this, this.I.b, q18.l(this.currentAccount), null, new e18(this, (byte) 1), null);
    }

    public final void t0(String str) {
        int i = this.currentAccount;
        b18 e = b18.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        l0();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u0(TL_feed.TL_interestCategories tL_interestCategories) {
        boolean z;
        HashSet hashSet;
        boolean equals;
        ArrayList j = b18.j(tL_interestCategories.categories);
        HashSet hashSet2 = new HashSet(tL_interestCategories.selected);
        int size = j.size();
        ArrayList arrayList = this.r;
        if (size == arrayList.size()) {
            for (int i = 0; i < j.size(); i++) {
                TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) j.get(i);
                TL_feed.InterestCategory interestCategory2 = (TL_feed.InterestCategory) arrayList.get(i);
                if (interestCategory.id == interestCategory2.id && TextUtils.equals(interestCategory.title, interestCategory2.title) && TextUtils.equals(interestCategory.emoji, interestCategory2.emoji) && interestCategory.emoji_document_id == interestCategory2.emoji_document_id) {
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
