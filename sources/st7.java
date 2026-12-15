// default package

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class st7 extends tjc {
    public String E;
    public iva F;
    public boolean G;
    public boolean H;
    public final hu7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public ca7 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public st7(hu7 hu7Var) {
        this.e = hu7Var;
    }

    @Override // tjc
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        if (this.h != 0 || !TextUtils.isEmpty(this.E)) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                gy4 gy4Var = new gy4((Object) this, (byte) 23);
                int i2 = rt7.b;
                gic M = gic.M(rt7.class);
                M.y = longValue;
                M.H = gy4Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                gic e = gic.e(-1, hi6.M0(2131747813, null));
                e.g = false;
                arrayList.add(e);
            }
            if (!this.s && this.w) {
                arrayList.add(gic.q(-2, 6));
            }
        } else if (!this.H && this.w) {
            gic e2 = gic.e(-1, hi6.M0(2131747930, null));
            e2.g = false;
            arrayList.add(e2);
        }
        arrayList.add(gic.E(hi6.M0(2131747929, null)));
    }

    @Override // tjc
    public final CharSequence b0() {
        return hi6.M0(2131747931, null);
    }

    @Override // tjc
    public final void c0(gic gicVar, View view) {
        long j = gicVar.y;
        if (j != 0) {
            h0(j);
        }
    }

    @Override // tjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        iva a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 17);
        this.F = a;
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        k0();
        this.a.k(new zo7(this, (byte) 1));
        return this.fragmentView;
    }

    @Override // tjc
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    public final void e0(String str, TLObject tLObject, boolean z) {
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.equals(str, TextUtils.isEmpty(this.E) ? null : this.E)) {
            if (!(tLObject instanceof TL_feed.HiddenChannels)) {
                this.s = true;
                return;
            }
            TL_feed.HiddenChannels hiddenChannels = (TL_feed.HiddenChannels) tLObject;
            getMessagesController().k4(hiddenChannels.users, false);
            getMessagesController().d4(hiddenChannels.chats, false);
            ArrayList arrayList = this.f;
            if (z) {
                arrayList.clear();
            }
            ArrayList<TL_feed.HiddenChannel> arrayList2 = hiddenChannels.items;
            int size = arrayList2.size();
            while (i < size) {
                TL_feed.HiddenChannel hiddenChannel = arrayList2.get(i);
                i++;
                TLRPC.Peer peer = hiddenChannel.peer;
                long j = peer == null ? 0L : -si3.n(peer);
                if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            String str2 = hiddenChannels.next_offset;
            this.n = str2;
            boolean isEmpty = TextUtils.isEmpty(str2);
            this.s = isEmpty;
            this.w = true;
            if (str == null) {
                this.h = hiddenChannels.count;
                if (z && isEmpty) {
                    ArrayList arrayList3 = eu7.e(this.currentAccount).g;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
            k0();
        }
    }

    public final void f0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = eu7.e(this.currentAccount).g;
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        if (!isFinishing()) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = this.f;
            if (!arrayList2.contains(valueOf)) {
                this.H = false;
                arrayList2.add(Math.min(i, arrayList2.size()), Long.valueOf(j));
                int i2 = this.h + 1;
                this.h = i2;
                hu7 hu7Var = this.e;
                if (hu7Var != null) {
                    lu7 lu7Var = hu7Var.b;
                    lu7Var.f = true;
                    lu7Var.I = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
                k0();
                m41.b0(this).g0(tL_error, false);
                return;
            }
        }
        m41.e0(tL_error);
    }

    public final void g0(boolean z) {
        if (z) {
            if (this.x != 0) {
                getConnectionsManager().cancelRequest(this.x, true);
            }
            this.x = 0;
            this.r = false;
            this.n = "";
            this.s = false;
        }
        if (this.r || this.s) {
            return;
        }
        this.r = true;
        String str = TextUtils.isEmpty(this.E) ? null : this.E;
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        tL_feed_getHiddenChannels.query = str;
        String str2 = this.n;
        String str3 = str2 != null ? str2 : "";
        tL_feed_getHiddenChannels.offset = str3;
        tL_feed_getHiddenChannels.limit = 50;
        this.x = getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new ik1((Object) this, (Object) str, TextUtils.isEmpty(str3), (byte) 11));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(long j) {
        Bundle k = d37.k(j, "chat_id");
        if (getMessagesController().C(k, this, null, null)) {
            presentFragment(new gw1(k));
        }
    }

    public final void i0(String str) {
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.E)) {
            return;
        }
        this.E = str;
        ca7 ca7Var = this.y;
        if (ca7Var != null) {
            bm.r(ca7Var);
        }
        ca7 ca7Var2 = new ca7(this, (byte) 17);
        this.y = ca7Var2;
        bm.g3(ca7Var2, str == null ? 0L : 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j) {
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.H = true;
            }
            eu7.m(this.currentAccount, j, new qt7(this, j, indexOf, (byte) 0), false);
            hu7 hu7Var = this.e;
            if (hu7Var != null) {
                int i = this.h;
                lu7 lu7Var = hu7Var.b;
                lu7Var.f = true;
                lu7Var.I = i;
            }
            this.a.h3.O(true);
            k0();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            e eVar = null;
            SpannableStringBuilder V2 = M0 == null ? null : bm.V2(hi6.a0(null, null, 2131747917, M0.title));
            if (this.h != 0) {
                if (V2 != null) {
                    m41.b0(this).Q(R.raw.news_thumb_up, 36, V2).j();
                }
            } else {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                bm.g3(new fj7(this, eVar, V2, (byte) 13), 300L);
            }
        }
    }

    public final void k0() {
        iva ivaVar = this.F;
        if (ivaVar == null || this.G) {
            return;
        }
        ivaVar.setVisibility(this.h >= 7 ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        TLRPC.Chat Q;
        ArrayList arrayList = new ArrayList(eu7.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().M0(l) == null && (Q = getMessagesStorage().Q(l.longValue())) != null) {
                getMessagesController().b4(Q, true);
            }
        }
        g0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ca7 ca7Var = this.y;
        if (ca7Var != null) {
            bm.r(ca7Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
