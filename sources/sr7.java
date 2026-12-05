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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sr7 extends chc {
    public String E;
    public usa F;
    public boolean G;
    public boolean H;
    public final hs7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public ob7 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public sr7(hs7 hs7Var) {
        this.e = hs7Var;
    }

    @Override // chc
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        if (this.h != 0 || !TextUtils.isEmpty(this.E)) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                ix4 ix4Var = new ix4((Object) this, (byte) 23);
                int i2 = rr7.b;
                rfc L = rfc.L(rr7.class);
                L.y = longValue;
                L.H = ix4Var;
                arrayList.add(L);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                rfc e = rfc.e(-1, ag6.M0(2131747845, null));
                e.g = false;
                arrayList.add(e);
            }
            if (!this.s && this.w) {
                arrayList.add(rfc.q(-2, 6));
            }
        } else if (!this.H && this.w) {
            rfc e2 = rfc.e(-1, ag6.M0(2131747962, null));
            e2.g = false;
            arrayList.add(e2);
        }
        arrayList.add(rfc.D(ag6.M0(2131747961, null)));
    }

    @Override // chc
    public final CharSequence a0() {
        return ag6.M0(2131747963, null);
    }

    @Override // chc
    public final void b0(rfc rfcVar, View view) {
        long j = rfcVar.y;
        if (j != 0) {
            g0(j);
        }
    }

    @Override // chc
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override // chc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        usa a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new p20(this, (byte) 17);
        this.F = a;
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        j0();
        this.a.j(new qr7(this, (byte) 0));
        return this.fragmentView;
    }

    public final void d0(String str, TLObject tLObject, boolean z) {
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
                long j = peer == null ? 0L : -uh3.n(peer);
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
                    ArrayList arrayList3 = es7.e(this.currentAccount).g;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                }
            }
            wa waVar = this.a;
            if (waVar != null) {
                waVar.g3.O(true);
            }
            j0();
        }
    }

    public final void e0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = es7.e(this.currentAccount).g;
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
                hs7 hs7Var = this.e;
                if (hs7Var != null) {
                    ls7 ls7Var = hs7Var.b;
                    ls7Var.f = true;
                    ls7Var.J = i2;
                }
                wa waVar = this.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                }
                j0();
                c41.b0(this).g0(tL_error, false);
                return;
            }
        }
        c41.e0(tL_error);
    }

    public final void f0(boolean z) {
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
        this.x = getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new wj1((Object) this, (Object) str, TextUtils.isEmpty(str3), (byte) 10));
    }

    public final void g0(long j) {
        Bundle k = wx6.k(j, "chat_id");
        if (getMessagesController().C(k, this, null, null)) {
            presentFragment(new bw1(k));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.E)) {
            return;
        }
        this.E = str;
        ob7 ob7Var = this.y;
        if (ob7Var != null) {
            pl.r(ob7Var);
        }
        ob7 ob7Var2 = new ob7(this, (byte) 13);
        this.y = ob7Var2;
        pl.f3(ob7Var2, str == null ? 0L : 300L);
    }

    public final void i0(long j) {
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.H = true;
            }
            es7.k(this.currentAccount, j, new pr7(this, j, indexOf, (byte) 0), false);
            hs7 hs7Var = this.e;
            if (hs7Var != null) {
                int i = this.h;
                ls7 ls7Var = hs7Var.b;
                ls7Var.f = true;
                ls7Var.J = i;
            }
            this.a.g3.O(true);
            j0();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            e eVar = null;
            SpannableStringBuilder U2 = M0 == null ? null : pl.U2(ag6.a0(null, null, 2131747949, M0.title));
            if (this.h != 0) {
                if (U2 != null) {
                    c41.b0(this).Q(R.raw.news_thumb_up, 36, U2).j();
                }
            } else {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                pl.f3(new wh7((Object) this, (Object) eVar, (Object) U2, (byte) 12), 300L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        usa usaVar = this.F;
        if (usaVar == null || this.G) {
            return;
        }
        usaVar.setVisibility(this.h >= 7 ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        TLRPC.Chat Q;
        ArrayList arrayList = new ArrayList(es7.e(this.currentAccount).g);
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
        f0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ob7 ob7Var = this.y;
        if (ob7Var != null) {
            pl.r(ob7Var);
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
