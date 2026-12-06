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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ss7 extends jhc implements ut7 {
    public rs7 F;
    public int H;
    public final xu4 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean x;
    public final ArrayList r = new ArrayList();
    public final HashSet s = new HashSet();
    public final HashSet w = new HashSet();
    public final ArrayList y = new ArrayList();
    public final HashSet E = new HashSet();
    public final HashSet G = new HashSet();
    public int I = -1;

    public ss7(xu4 xu4Var) {
        this.e = xu4Var;
    }

    public static zc4 e0(String str) {
        zc4 zc4Var = new zc4("settings_".concat(str), str);
        zc4Var.d = true;
        return zc4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        int i = 0;
        Object[] objArr = 0;
        arrayList.add(yfc.F(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(yfc.v(fg6.M0(2131747959, null)));
                zc4 e0 = e0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    xc4 xc4Var = new xc4(interestCategory.title, valueOf, interestCategory.emoji);
                    xc4Var.d = interestCategory.emoji_document_id;
                    e0.i.add(xc4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        e0.j.add(valueOf);
                    }
                }
                e0.k = new ns7(this, (byte) 2);
                arrayList.add(yc4.i(e0));
                arrayList.add(yfc.D(fg6.M0(2131747958, null)));
            }
        }
        boolean p = getUserConfig().p();
        boolean z = p && ks7.e(this.currentAccount).d;
        if (p) {
            if (this.F == null) {
                rs7 rs7Var = new rs7(this, getParentActivity(), getResourceProvider());
                this.F = rs7Var;
                TextView[] textViewArr = {rs7Var.c, rs7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(ul.o());
                }
                this.F.setPadding(ul.M(20.0f), ul.M(15.0f), ul.M(21.0f), ul.M(4.0f));
                this.F.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = at7.l(this.currentAccount);
            String A0 = jbc.A0(jbc.F0(l, null, null, true));
            this.F.a(fg6.M0(2131747952, null).concat(" "), A0 == null ? l : A0, null, new os7(this, objArr == true ? 1 : 0), false, null, null);
            this.F.updateColors();
            arrayList.add(yfc.j(10, this.F));
            yfc i4 = yfc.i(2, fg6.M0(2131747953, null));
            i4.M(z);
            arrayList.add(i4);
            arrayList.add(yfc.F(11, ul.M(14.0f)));
        }
        if (z) {
            arrayList.add(yfc.v(fg6.M0(2131747936, null)));
            zc4 e02 = e0("languages");
            rr7.h0(e02, this.currentAccount, this.G);
            e02.k = new ns7(this, (byte) 3);
            arrayList.add(yc4.i(e02));
            arrayList.add(yfc.F(12, ul.M(14.0f)));
        }
        yfc i5 = yfc.i(1, fg6.M0(2131747961, null));
        i5.M(ks7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(yfc.D(fg6.M0(2131747960, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(yfc.v(fg6.M0(2131747966, null)));
            zc4 e03 = e0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                wg7 wg7Var = (wg7) obj2;
                e03.i.add(new xc4(wg7Var.b, String.valueOf(wg7Var.a), null));
                if (this.E.contains(Integer.valueOf(wg7Var.a))) {
                    e03.j.add(String.valueOf(wg7Var.a));
                }
            }
            e03.k = new ns7(this, (byte) 4);
            arrayList.add(yc4.i(e03));
            arrayList.add(yfc.D(fg6.M0(2131747965, null)));
        }
        if (this.H > 0) {
            String M0 = fg6.M0(2131747964, null);
            String valueOf2 = String.valueOf(this.H);
            yfc yfcVar = new yfc(43);
            yfcVar.d = 3;
            yfcVar.m = M0;
            yfcVar.n = valueOf2;
            arrayList.add(yfcVar);
            arrayList.add(yfc.D(fg6.M0(2131747962, null)));
        }
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131747967, null);
    }

    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        int i = yfcVar.d;
        if (i == 3) {
            presentFragment(new yr7(new ns7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !ks7.e(i2).a;
            if (!qh7.s1(i2).a4.getBoolean("news_src_archive_answered", false)) {
                qh7.s1(i2).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            ks7 e = ks7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else {
            if (i != 2) {
                return;
            }
            boolean z2 = ks7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && ks7.g(this.currentAccount) == null) {
                HashSet hashSet = this.G;
                hashSet.clear();
                hashSet.addAll(ks7.c(this.currentAccount));
                ks7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!qh7.s1(i3).a4.getBoolean("news_tr_answered", false)) {
                qh7.s1(i3).a4.edit().putBoolean("news_tr_answered", true).apply();
            }
            ks7 e2 = ks7.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        }
        this.f = true;
        this.a.h3.O(true);
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        ya yaVar = this.a;
        qs7 qs7Var = new qs7(this);
        qs7Var.m = false;
        qs7Var.C = true;
        qs7Var.o(n63.h);
        qs7Var.n(350L);
        yaVar.setItemAnimator(qs7Var);
        return this.fragmentView;
    }

    public final void d0() {
        this.f = true;
        this.a.h3.O(true);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.R) {
            if (!this.h) {
                HashSet hashSet = this.E;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(ks7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    wg7 wg7Var = (wg7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(wg7Var.a))) {
                        hashSet.add(Integer.valueOf(wg7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.G;
                hashSet3.clear();
                HashSet g = ks7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(ks7.c(this.currentAccount));
                }
            }
            ya yaVar = this.a;
            if (yaVar != null) {
                yaVar.h3.O(true);
            }
        }
    }

    public final /* synthetic */ void f0(HashSet hashSet) {
        HashSet hashSet2 = this.G;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        ks7.o(this.currentAccount, hashSet2);
        this.n = true;
        d0();
    }

    public final void g0(String str) {
        if (str.equals(at7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.G;
        if (equals) {
            d3f.b(this, bd4.P, at7.l(this.currentAccount), new HashSet(hashSet), null, new ns7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        ks7.o(this.currentAccount, hashSet);
        this.n = true;
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        int parseInt = Integer.parseInt(str);
        Integer valueOf = Integer.valueOf(parseInt);
        HashSet hashSet = this.E;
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
            hashSet2.add(Integer.valueOf(((wg7) obj).a));
        }
        ks7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        d0();
    }

    public final void i0(TLObject tLObject) {
        ya yaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            ks7 e = ks7.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (!m0(tL_interestCategories) || (yaVar = this.a) == null) {
                return;
            }
            yaVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = ks7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.H) {
                this.H = i;
                ya yaVar = this.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                }
            }
        }
    }

    public final void k0() {
        d3f.b(this, this.F.b, at7.l(this.currentAccount), null, new ns7(this, (byte) 1), null);
    }

    public final void l0(String str) {
        int i = this.currentAccount;
        ks7 e = ks7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m0(TL_feed.TL_interestCategories tL_interestCategories) {
        boolean z;
        HashSet hashSet;
        boolean equals;
        ArrayList j = ks7.j(tL_interestCategories.categories);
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
    public final boolean onFragmentCreate() {
        ArrayList d = ks7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        final byte b = 0;
        if (arrayList.isEmpty()) {
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            int i = 0;
            while (i < size) {
                Object obj = T0.get(i);
                i++;
                wg7 wg7Var = (wg7) obj;
                if (ks7.i(wg7Var)) {
                    arrayList.add(wg7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(ks7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            wg7 wg7Var2 = (wg7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(wg7Var2.a))) {
                this.E.add(Integer.valueOf(wg7Var2.a));
            }
        }
        HashSet g = ks7.g(this.currentAccount);
        HashSet hashSet2 = this.G;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(ks7.c(this.currentAccount));
        }
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        final byte b2 = 1;
        tL_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new RequestDelegate(this) { // from class: ls7
            public final /* synthetic */ ss7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final ss7 ss7Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        ul.e3(new Runnable() { // from class: ms7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                TLObject tLObject2 = tLObject;
                                ss7 ss7Var2 = ss7Var;
                                switch (b5) {
                                    case 0:
                                        ss7Var2.i0(tLObject2);
                                        break;
                                    default:
                                        ss7Var2.j0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        ul.e3(new Runnable() { // from class: ms7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                ss7 ss7Var2 = ss7Var;
                                switch (b52) {
                                    case 0:
                                        ss7Var2.i0(tLObject2);
                                        break;
                                    default:
                                        ss7Var2.j0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        TL_feed.TL_interestCategories f = ks7.f(this.currentAccount);
        if (f != null) {
            m0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new ix0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new RequestDelegate(this) { // from class: ls7
            public final /* synthetic */ ss7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b;
                final ss7 ss7Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        ul.e3(new Runnable() { // from class: ms7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                TLObject tLObject2 = tLObject;
                                ss7 ss7Var2 = ss7Var;
                                switch (b52) {
                                    case 0:
                                        ss7Var2.i0(tLObject2);
                                        break;
                                    default:
                                        ss7Var2.j0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        ul.e3(new Runnable() { // from class: ms7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                ss7 ss7Var2 = ss7Var;
                                switch (b52) {
                                    case 0:
                                        ss7Var2.i0(tLObject2);
                                        break;
                                    default:
                                        ss7Var2.j0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        getNotificationCenter().a(this, yt7.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        xu4 xu4Var;
        getNotificationCenter().n(this, yt7.R);
        super.onFragmentDestroy();
        boolean z = this.x;
        HashSet hashSet = this.s;
        boolean z2 = (!z || hashSet.isEmpty() || hashSet.equals(this.w)) ? false : true;
        boolean z3 = this.h;
        boolean z4 = this.f;
        boolean z5 = z4 || z2;
        if (z4 && (xu4Var = this.e) != null) {
            rr7 rr7Var = (rr7) xu4Var.b;
            rr7Var.n0 = null;
            nr7[] nr7VarArr = rr7Var.b;
            rr7Var.V1(nr7VarArr[0]);
            rr7Var.V1(nr7VarArr[1]);
            rr7Var.n0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        ps7 ps7Var = new ps7(new boolean[]{false}, iArr, z5, this.e, z3);
        if (z2) {
            iArr[0] = 2;
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setInterestCategories, new dg7(i, (Object) tL_feed_setInterestCategories, (Object) ps7Var, (byte) 12));
        }
        if (z3) {
            iArr[0] = iArr[0] + 1;
            ks7.l(i, ps7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            ks7.k(i, ps7Var);
        }
        ps7Var.a(Boolean.TRUE);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        int i = this.I;
        this.I = -1;
        if (i < 0 || i == this.H) {
            return;
        }
        ul.f3(new ej7((Object) this, i, (byte) 4), i == 0 ? 320L : 0L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
