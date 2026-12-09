// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mc2 extends e implements zu7 {
    public ic2 E;
    public long F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public jc2 a;
    public hf9 b;
    public eua c;
    public n54 d;
    public lc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public de r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final /* synthetic */ void Z(de[] deVarArr) {
        try {
            deVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        deVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        dv7 f = dv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(dv7.V, this.h, 0, bool, bool);
        bm.g3(new zb2(this, (byte) 2), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    public final /* synthetic */ void a0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.v6));
        hashSet.add(Integer.valueOf(nwb.u6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.g9));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final /* synthetic */ void b0(de[] deVarArr, TLRPC.Chat chat, ki5 ki5Var) {
        de deVar = deVarArr[0];
        if (deVar != null) {
            try {
                deVar.dismiss();
            } catch (Throwable unused) {
            }
            deVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        dv7 f = dv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(dv7.V, this.h, 0, bool, bool);
        bm.g3(new zb2(this, (byte) 1), 1000L);
        if (ki5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            ki5Var.finishFragment();
        }
    }

    public final /* synthetic */ void c0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.O = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(kh6.M0(2131751347, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 25));
        eua a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new z20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.e = new lc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n54 n54Var = new n54(context, null);
        this.d = n54Var;
        n54Var.b();
        this.d.setText(kh6.M0(2131747837, null));
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new ra6(1, false));
        hf9 hf9Var2 = this.b;
        jc2 jc2Var = new jc2(this, context);
        this.a = jc2Var;
        hf9Var2.setAdapter(jc2Var);
        this.b.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        frameLayout.addView(this.d, k1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, ki5 ki5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!we2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new n92(this, ki5Var, b), null);
            return;
        }
        de[] deVarArr = {ki5Var == null ? new de(3, null, getParentActivity()) : null};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = xi7.i1(this.f);
        tL_channels_setDiscussionGroup.group = xi7.i1(chat);
        bm.g3(new ac2(this, deVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new jv0((Object) this, (Object) deVarArr, (Object) chat, (Object) ki5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ic2 ic2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == dv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.F) {
                this.h = chatFull;
                e0();
                g0();
                return;
            }
            TLRPC.Chat chat2 = this.n;
            if (chat2 == null || chat2.id != j) {
                return;
            }
            try {
                this.r.dismiss();
            } catch (Throwable unused) {
            }
            this.r = null;
            f0(this.n, false);
            this.n = null;
            return;
        }
        if (i != 2) {
            if (i == dv7.A1) {
                if ((-this.F) == ((Long) objArr[0]).longValue()) {
                    jq5 jq5Var = this.parentLayout;
                    if (jq5Var == null || jq5Var.getLastFragment() != this) {
                        removeSelfFromStack();
                        return;
                    } else {
                        finishFragment();
                        return;
                    }
                }
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i3 = xi7.w5;
        if ((intValue & TLObject.FLAG_13) == 0 || this.f == null) {
            return;
        }
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f.id));
        if (M02 != null) {
            this.f = M02;
        }
        if (this.w.size() > 0 && (M0 = getMessagesController().M0(Long.valueOf(((TLRPC.Chat) this.w.get(0)).id))) != null) {
            this.w.set(0, M0);
        }
        if (!this.s) {
            chat = this.f;
        } else if (this.w.size() > 0) {
            chat = (TLRPC.Chat) this.w.get(0);
        }
        if (chat == null || (ic2Var = this.E) == null) {
            return;
        }
        if (!this.Q) {
            ic2Var.setJoinRequest(chat.join_request);
        }
        if (this.P) {
            return;
        }
        this.E.setJoinToSend(chat.join_to_send);
    }

    public final void e0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            eua euaVar = this.c;
            if (euaVar != null) {
                euaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new tf(this, (byte) 13));
        }
    }

    public final void f0(TLRPC.Chat chat, boolean z) {
        String a0;
        TLRPC.ChatFull N0 = getMessagesController().N0(chat.id);
        byte b = 0;
        if (N0 == null) {
            if (z) {
                getMessagesController().e3(0, chat.id, true);
                this.n = chat;
                this.r = new de(3, null, getParentActivity());
                bm.g3(new zb2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        lxb.X(textView, nwb.j5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((kh6.a0 ? 5 : 3) | 48);
        if (we2.t0(chat)) {
            boolean t0 = we2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? kh6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751336, str, chat2.title) : kh6.a0("DiscussionLinkGroupPublicAlert", null, 2131751335, str, chat2.title);
        } else {
            a0 = kh6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751334, chat.title, this.f.title);
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = k10.l(a0, "\n\n");
            l.append(kh6.M0(2131751337, null));
            a0 = l.toString();
        }
        textView.setText(bm.V2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.s(bm.M(12.0f));
        lf0 lf0Var = new lf0(getParentActivity());
        lf0Var.setRoundRadius(bm.M(20.0f));
        frameLayout.addView(lf0Var, k1f.d(40, 40.0f, (kh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        bh4.w(textView2, nwb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((kh6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = kh6.a0;
        frameLayout.addView(textView2, k1f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, k1f.d(-2, -2.0f, (kh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        zc0Var.p(chat);
        lf0Var.g(chat, zc0Var);
        alertDialog$Builder.j(kh6.M0(2131751338, null), new cf((Object) this, (Object) N0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        showDialog(alertDialog$Builder.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0() {
        int i;
        TLRPC.Chat chat;
        jc2 jc2Var;
        eua euaVar;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z = this.s;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.F));
        this.f = M0;
        if (M0 == null) {
            return;
        }
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        int i2 = 1;
        this.N = 1;
        if (z) {
            if (this.h.linked_chat_id == 0) {
                this.N = 2;
                this.G = 1;
                i2 = 2;
            }
            this.H = i2;
            i = this.w.size() + i2;
            this.N = i;
            this.I = i;
            if (this.h.linked_chat_id != 0) {
                int i3 = i + 1;
                this.N = i3;
                this.G = i;
                i = i3;
            }
        } else {
            this.H = 1;
            int size = this.w.size();
            int i4 = 1 + size;
            this.I = i4;
            i = 2 + size;
            this.N = i;
            this.G = i4;
        }
        this.N = i + 1;
        this.K = i;
        if (z) {
            if (this.w.size() > 0 && this.h.linked_chat_id != 0) {
                chat = (TLRPC.Chat) this.w.get(0);
            }
            jc2Var = this.a;
            if (jc2Var != null) {
                jc2Var.f();
            }
            euaVar = this.c;
            if (euaVar == null) {
                euaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!we2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.N;
            this.N = i5 + 1;
            this.L = i5;
        }
        jc2Var = this.a;
        if (jc2Var != null) {
        }
        euaVar = this.c;
        if (euaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cc2 cc2Var = new cc2(this, (byte) 0);
        arrayList.add(new nxb(this.b, 0, new Class[]{jp6.class}, new String[]{"statusColor"}, (Drawable[]) null, cc2Var, nwb.y6));
        arrayList.add(new nxb(this.b, 0, new Class[]{jp6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cc2Var, nwb.n6));
        return arrayList;
    }

    public final void h0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.b != null) {
                int x0 = nwb.x0(null, nwb.y6, false);
                int x02 = nwb.x0(null, nwb.n6, false);
                if (this.R && x0 == this.S && x02 == this.T) {
                    return;
                }
                this.R = true;
                this.S = x0;
                this.T = x02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.b.getChildCount();
                    } else {
                        hf9 hf9Var = this.b;
                        hiddenChildCount = i == 1 ? hf9Var.getHiddenChildCount() : i == 2 ? hf9Var.getCachedChildCount() : hf9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.b.getChildAt(i2);
                        } else {
                            hf9 hf9Var2 = this.b;
                            X = i == 1 ? hf9Var2.X(i2) : i == 2 ? hf9Var2.Q(i2) : hf9Var2.P(i2);
                        }
                        if (X instanceof jp6) {
                            jp6 jp6Var = (jp6) X;
                            jp6Var.P = true;
                            jp6Var.I = x0;
                            jp6Var.J = x02;
                            if (i != 0) {
                                ((jp6) X).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, dv7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, dv7.A1);
        e0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        jc2 jc2Var = this.a;
        if (jc2Var != null) {
            jc2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
