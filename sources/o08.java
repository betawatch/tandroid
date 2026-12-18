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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o08 extends msc implements r18 {
    public n08 I;
    public int K;
    public final ah3 e;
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

    public o08(ah3 ah3Var) {
        this.e = ah3Var;
    }

    public static gh4 l0(String str) {
        gh4 gh4Var = new gh4("settings_".concat(str), str);
        gh4Var.d = true;
        return gh4Var;
    }

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        m08 m08Var = new m08(this);
        m08Var.m = false;
        m08Var.C = true;
        m08Var.o(i83.h);
        m08Var.n(350L);
        zaVar.setItemAnimator(m08Var);
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(h08.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ko7 ko7Var = (ko7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(ko7Var.a))) {
                        hashSet.add(Integer.valueOf(ko7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = h08.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(h08.c(this.currentAccount));
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.k3.O(true);
            }
        }
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        int i = 0;
        arrayList.add(zqc.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(zqc.v(on6.M0(2131747890, null)));
                gh4 l0 = l0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    eh4 eh4Var = new eh4(interestCategory.title, valueOf, interestCategory.emoji);
                    eh4Var.d = interestCategory.emoji_document_id;
                    l0.i.add(eh4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        l0.j.add(valueOf);
                    }
                }
                l0.k = new k08(this, (byte) 2);
                arrayList.add(fh4.i(l0));
                arrayList.add(zqc.E(on6.M0(2131747889, null)));
            }
        }
        boolean p = getUserConfig().p();
        boolean z = p && h08.e(this.currentAccount).d;
        byte b = 4;
        if (p) {
            if (this.I == null) {
                n08 n08Var = new n08(this, getParentActivity(), getResourceProvider());
                this.I = n08Var;
                TextView[] textViewArr = {n08Var.c, n08Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(cm.o());
                }
                this.I.setPadding(cm.M(20.0f), cm.M(15.0f), cm.M(21.0f), cm.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = v08.l(this.currentAccount);
            String A0 = rmc.A0(rmc.F0(l, null, null, true));
            this.I.a(on6.M0(2131747883, null).concat(" "), A0 == null ? l : A0, null, new k67(this, b), false, null, null);
            this.I.updateColors();
            arrayList.add(zqc.j(10, this.I));
            zqc i4 = zqc.i(2, on6.M0(2131747884, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(zqc.G(11, cm.M(14.0f)));
        }
        if (z) {
            arrayList.add(zqc.v(on6.M0(2131747867, null)));
            gh4 l02 = l0("languages");
            pz7.o0(l02, this.currentAccount, this.J);
            l02.k = new k08(this, (byte) 3);
            arrayList.add(fh4.i(l02));
            arrayList.add(zqc.G(12, cm.M(14.0f)));
        }
        zqc i5 = zqc.i(1, on6.M0(2131747892, null));
        i5.N(h08.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(zqc.E(on6.M0(2131747891, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(zqc.v(on6.M0(2131747897, null)));
            gh4 l03 = l0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ko7 ko7Var = (ko7) obj2;
                l03.i.add(new eh4(ko7Var.b, String.valueOf(ko7Var.a), null));
                if (this.H.contains(Integer.valueOf(ko7Var.a))) {
                    l03.j.add(String.valueOf(ko7Var.a));
                }
            }
            l03.k = new k08(this, (byte) 4);
            arrayList.add(fh4.i(l03));
            arrayList.add(zqc.E(on6.M0(2131747896, null)));
        }
        if (this.K > 0) {
            String M0 = on6.M0(2131747895, null);
            String valueOf2 = String.valueOf(this.K);
            zqc zqcVar = new zqc(43);
            zqcVar.d = 3;
            zqcVar.m = M0;
            zqcVar.n = valueOf2;
            arrayList.add(zqcVar);
            arrayList.add(zqc.E(on6.M0(2131747893, null)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // msc
    public final CharSequence h0() {
        return on6.M0(2131747898, null);
    }

    @Override // msc
    public final void i0(zqc zqcVar, View view) {
        int i = zqcVar.d;
        if (i == 3) {
            presentFragment(new vz7(new k08(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !h08.e(i2).a;
            if (!ep7.s1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                ep7.s1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            h08 e = h08.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else {
            if (i != 2) {
                return;
            }
            boolean z2 = h08.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && h08.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(h08.c(this.currentAccount));
                h08.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!ep7.s1(i3).d4.getBoolean("news_tr_answered", false)) {
                ep7.s1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            h08 e2 = h08.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        }
        this.f = true;
        this.a.k3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // msc
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void k0() {
        this.f = true;
        this.a.k3.O(true);
    }

    public final /* synthetic */ void m0(HashSet hashSet) {
        HashSet hashSet2 = this.J;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        h08.o(this.currentAccount, hashSet2);
        this.n = true;
        k0();
    }

    public final void n0(String str) {
        if (str.equals(v08.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            rgf.b(this, ih4.S, v08.l(this.currentAccount), new HashSet(hashSet), null, new k08(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        h08.o(this.currentAccount, hashSet);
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
            hashSet2.add(Integer.valueOf(((ko7) obj).a));
        }
        h08.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList d = h08.d(this.currentAccount);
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
                ko7 ko7Var = (ko7) obj;
                if (h08.i(ko7Var)) {
                    arrayList.add(ko7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(h08.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ko7 ko7Var2 = (ko7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(ko7Var2.a))) {
                this.H.add(Integer.valueOf(ko7Var2.a));
            }
        }
        HashSet g = h08.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(h08.c(this.currentAccount));
        }
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        final byte b2 = 1;
        tL_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new RequestDelegate(this) { // from class: i08
            public final /* synthetic */ o08 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final o08 o08Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        cm.f3(new Runnable() { // from class: j08
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                TLObject tLObject2 = tLObject;
                                o08 o08Var2 = o08Var;
                                switch (b5) {
                                    case 0:
                                        o08Var2.p0(tLObject2);
                                        break;
                                    default:
                                        o08Var2.q0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        cm.f3(new Runnable() { // from class: j08
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                o08 o08Var2 = o08Var;
                                switch (b52) {
                                    case 0:
                                        o08Var2.p0(tLObject2);
                                        break;
                                    default:
                                        o08Var2.q0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        TL_feed.TL_interestCategories f = h08.f(this.currentAccount);
        if (f != null) {
            t0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new by0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new RequestDelegate(this) { // from class: i08
            public final /* synthetic */ o08 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b;
                final o08 o08Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        cm.f3(new Runnable() { // from class: j08
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                TLObject tLObject2 = tLObject;
                                o08 o08Var2 = o08Var;
                                switch (b52) {
                                    case 0:
                                        o08Var2.p0(tLObject2);
                                        break;
                                    default:
                                        o08Var2.q0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        cm.f3(new Runnable() { // from class: j08
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                o08 o08Var2 = o08Var;
                                switch (b52) {
                                    case 0:
                                        o08Var2.p0(tLObject2);
                                        break;
                                    default:
                                        o08Var2.q0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        getNotificationCenter().a(this, v18.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ah3 ah3Var;
        getNotificationCenter().n(this, v18.R);
        super.onFragmentDestroy();
        boolean z = this.x;
        HashSet hashSet = this.s;
        boolean z2 = (!z || hashSet.isEmpty() || hashSet.equals(this.w)) ? false : true;
        boolean z3 = this.h;
        boolean z4 = this.f;
        boolean z5 = z4 || z2;
        if (z4 && (ah3Var = this.e) != null) {
            pz7 pz7Var = (pz7) ah3Var.a;
            pz7Var.q0 = null;
            lz7[] lz7VarArr = pz7Var.b;
            pz7Var.g2(lz7VarArr[0]);
            pz7Var.g2(lz7VarArr[1]);
            pz7Var.w0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        l08 l08Var = new l08(new boolean[]{false}, iArr, z5, this.e, z3);
        if (z2) {
            iArr[0] = 2;
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setInterestCategories, new qn7(i, (Object) tL_feed_setInterestCategories, (Object) l08Var, (byte) 12));
        }
        if (z3) {
            iArr[0] = iArr[0] + 1;
            h08.l(i, l08Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            h08.k(i, l08Var);
        }
        l08Var.a(Boolean.TRUE);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i < 0 || i == this.K) {
            return;
        }
        cm.g3(new do7((Object) this, i, (byte) 5), i == 0 ? 320L : 0L);
    }

    public final void p0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            h08 e = h08.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (!t0(tL_interestCategories) || (zaVar = this.a) == null) {
                return;
            }
            zaVar.k3.O(true);
        }
    }

    public final void q0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = h08.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.K) {
                this.K = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                }
            }
        }
    }

    public final void r0() {
        rgf.b(this, this.I.b, v08.l(this.currentAccount), null, new k08(this, (byte) 1), null);
    }

    public final void s0(String str) {
        int i = this.currentAccount;
        h08 e = h08.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        k0();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t0(TL_feed.TL_interestCategories tL_interestCategories) {
        boolean z;
        HashSet hashSet;
        boolean equals;
        ArrayList j = h08.j(tL_interestCategories.categories);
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
