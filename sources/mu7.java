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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mu7 extends vjc implements ov7 {
    public lu7 F;
    public int H;
    public final yl4 e;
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

    public mu7(yl4 yl4Var) {
        this.e = yl4Var;
    }

    public static td4 f0(String str) {
        td4 td4Var = new td4("settings_".concat(str), str);
        td4Var.d = true;
        return td4Var;
    }

    @Override // vjc
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        int i = 0;
        arrayList.add(iic.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(iic.v(ii6.M0(2131747926, null)));
                td4 f0 = f0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    rd4 rd4Var = new rd4(interestCategory.title, valueOf, interestCategory.emoji);
                    rd4Var.d = interestCategory.emoji_document_id;
                    f0.i.add(rd4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        f0.j.add(valueOf);
                    }
                }
                f0.k = new iu7(this, (byte) 2);
                arrayList.add(sd4.i(f0));
                arrayList.add(iic.E(ii6.M0(2131747925, null)));
            }
        }
        boolean p = getUserConfig().p();
        boolean z = p && fu7.e(this.currentAccount).d;
        byte b = 3;
        if (p) {
            if (this.F == null) {
                lu7 lu7Var = new lu7(this, getParentActivity(), getResourceProvider());
                this.F = lu7Var;
                TextView[] textViewArr = {lu7Var.c, lu7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(bm.o());
                }
                this.F.setPadding(bm.M(20.0f), bm.M(15.0f), bm.M(21.0f), bm.M(4.0f));
                this.F.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = tu7.l(this.currentAccount);
            String A0 = zdc.A0(zdc.F0(l, null, null, true));
            this.F.a(ii6.M0(2131747919, null).concat(" "), A0 == null ? l : A0, null, new ec7(this, b), false, null, null);
            this.F.updateColors();
            arrayList.add(iic.j(10, this.F));
            iic i4 = iic.i(2, ii6.M0(2131747920, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(iic.G(11, bm.M(14.0f)));
        }
        if (z) {
            arrayList.add(iic.v(ii6.M0(2131747903, null)));
            td4 f02 = f0("languages");
            nt7.i0(f02, this.currentAccount, this.G);
            f02.k = new iu7(this, (byte) 3);
            arrayList.add(sd4.i(f02));
            arrayList.add(iic.G(12, bm.M(14.0f)));
        }
        iic i5 = iic.i(1, ii6.M0(2131747928, null));
        i5.N(fu7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(iic.E(ii6.M0(2131747927, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(iic.v(ii6.M0(2131747933, null)));
            td4 f03 = f0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ri7 ri7Var = (ri7) obj2;
                f03.i.add(new rd4(ri7Var.b, String.valueOf(ri7Var.a), null));
                if (this.E.contains(Integer.valueOf(ri7Var.a))) {
                    f03.j.add(String.valueOf(ri7Var.a));
                }
            }
            f03.k = new iu7(this, (byte) 4);
            arrayList.add(sd4.i(f03));
            arrayList.add(iic.E(ii6.M0(2131747932, null)));
        }
        if (this.H > 0) {
            String M0 = ii6.M0(2131747931, null);
            String valueOf2 = String.valueOf(this.H);
            iic iicVar = new iic(43);
            iicVar.d = 3;
            iicVar.m = M0;
            iicVar.n = valueOf2;
            arrayList.add(iicVar);
            arrayList.add(iic.E(ii6.M0(2131747929, null)));
        }
    }

    @Override // vjc
    public final CharSequence b0() {
        return ii6.M0(2131747934, null);
    }

    @Override // vjc
    public final void c0(iic iicVar, View view) {
        int i = iicVar.d;
        if (i == 3) {
            presentFragment(new tt7(new iu7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !fu7.e(i2).a;
            if (!mj7.s1(i2).a4.getBoolean("news_src_archive_answered", false)) {
                mj7.s1(i2).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            fu7 e = fu7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else {
            if (i != 2) {
                return;
            }
            boolean z2 = fu7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && fu7.g(this.currentAccount) == null) {
                HashSet hashSet = this.G;
                hashSet.clear();
                hashSet.addAll(fu7.c(this.currentAccount));
                fu7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!mj7.s1(i3).a4.getBoolean("news_tr_answered", false)) {
                mj7.s1(i3).a4.edit().putBoolean("news_tr_answered", true).apply();
            }
            fu7 e2 = fu7.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        }
        this.f = true;
        this.a.h3.O(true);
    }

    @Override // vjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        ku7 ku7Var = new ku7(this);
        ku7Var.m = false;
        ku7Var.C = true;
        ku7Var.o(f73.h);
        ku7Var.n(350L);
        zaVar.setItemAnimator(ku7Var);
        return this.fragmentView;
    }

    @Override // vjc
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.R) {
            if (!this.h) {
                HashSet hashSet = this.E;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(fu7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ri7 ri7Var = (ri7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(ri7Var.a))) {
                        hashSet.add(Integer.valueOf(ri7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.G;
                hashSet3.clear();
                HashSet g = fu7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(fu7.c(this.currentAccount));
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
        }
    }

    public final void e0() {
        this.f = true;
        this.a.h3.O(true);
    }

    public final /* synthetic */ void g0(HashSet hashSet) {
        HashSet hashSet2 = this.G;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        fu7.o(this.currentAccount, hashSet2);
        this.n = true;
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        if (str.equals(tu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.G;
        if (equals) {
            w5f.b(this, vd4.P, tu7.l(this.currentAccount), new HashSet(hashSet), null, new iu7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        fu7.o(this.currentAccount, hashSet);
        this.n = true;
        e0();
    }

    public final void i0(String str) {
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
            hashSet2.add(Integer.valueOf(((ri7) obj).a));
        }
        fu7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            fu7 e = fu7.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (!n0(tL_interestCategories) || (zaVar = this.a) == null) {
                return;
            }
            zaVar.h3.O(true);
        }
    }

    public final void k0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = fu7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.H) {
                this.H = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
            }
        }
    }

    public final void l0() {
        w5f.b(this, this.F.b, tu7.l(this.currentAccount), null, new iu7(this, (byte) 1), null);
    }

    public final void m0(String str) {
        int i = this.currentAccount;
        fu7 e = fu7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n0(TL_feed.TL_interestCategories tL_interestCategories) {
        boolean z;
        HashSet hashSet;
        boolean equals;
        ArrayList j = fu7.j(tL_interestCategories.categories);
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
        ArrayList d = fu7.d(this.currentAccount);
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
                ri7 ri7Var = (ri7) obj;
                if (fu7.i(ri7Var)) {
                    arrayList.add(ri7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(fu7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ri7 ri7Var2 = (ri7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(ri7Var2.a))) {
                this.E.add(Integer.valueOf(ri7Var2.a));
            }
        }
        HashSet g = fu7.g(this.currentAccount);
        HashSet hashSet2 = this.G;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(fu7.c(this.currentAccount));
        }
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        final byte b2 = 1;
        tL_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new RequestDelegate(this) { // from class: gu7
            public final /* synthetic */ mu7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final mu7 mu7Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        bm.f3(new Runnable() { // from class: hu7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                TLObject tLObject2 = tLObject;
                                mu7 mu7Var2 = mu7Var;
                                switch (b5) {
                                    case 0:
                                        mu7Var2.j0(tLObject2);
                                        break;
                                    default:
                                        mu7Var2.k0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        bm.f3(new Runnable() { // from class: hu7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                mu7 mu7Var2 = mu7Var;
                                switch (b52) {
                                    case 0:
                                        mu7Var2.j0(tLObject2);
                                        break;
                                    default:
                                        mu7Var2.k0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        TL_feed.TL_interestCategories f = fu7.f(this.currentAccount);
        if (f != null) {
            n0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new RequestDelegate(this) { // from class: gu7
            public final /* synthetic */ mu7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b;
                final mu7 mu7Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        bm.f3(new Runnable() { // from class: hu7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                TLObject tLObject2 = tLObject;
                                mu7 mu7Var2 = mu7Var;
                                switch (b52) {
                                    case 0:
                                        mu7Var2.j0(tLObject2);
                                        break;
                                    default:
                                        mu7Var2.k0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        bm.f3(new Runnable() { // from class: hu7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                mu7 mu7Var2 = mu7Var;
                                switch (b52) {
                                    case 0:
                                        mu7Var2.j0(tLObject2);
                                        break;
                                    default:
                                        mu7Var2.k0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        getNotificationCenter().a(this, sv7.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        yl4 yl4Var;
        getNotificationCenter().n(this, sv7.R);
        super.onFragmentDestroy();
        boolean z = this.x;
        HashSet hashSet = this.s;
        boolean z2 = (!z || hashSet.isEmpty() || hashSet.equals(this.w)) ? false : true;
        boolean z3 = this.h;
        boolean z4 = this.f;
        boolean z5 = z4 || z2;
        if (z4 && (yl4Var = this.e) != null) {
            nt7 nt7Var = (nt7) yl4Var.b;
            nt7Var.n0 = null;
            jt7[] jt7VarArr = nt7Var.b;
            nt7Var.Z1(jt7VarArr[0]);
            nt7Var.Z1(jt7VarArr[1]);
            nt7Var.q0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        ju7 ju7Var = new ju7(new boolean[]{false}, iArr, z5, this.e, z3);
        if (z2) {
            iArr[0] = 2;
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setInterestCategories, new xh7(i, (Object) tL_feed_setInterestCategories, (Object) ju7Var, (byte) 12));
        }
        if (z3) {
            iArr[0] = iArr[0] + 1;
            fu7.l(i, ju7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            fu7.k(i, ju7Var);
        }
        ju7Var.a(Boolean.TRUE);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        int i = this.I;
        this.I = -1;
        if (i < 0 || i == this.H) {
            return;
        }
        bm.g3(new ki7((Object) this, i, (byte) 5), i == 0 ? 320L : 0L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
