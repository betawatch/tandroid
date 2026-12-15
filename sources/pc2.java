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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pc2 extends e implements qv7 {
    public lc2 E;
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
    public mc2 a;
    public gg9 b;
    public lva c;
    public c64 d;
    public oc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public de r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final /* synthetic */ void a0(de[] deVarArr) {
        try {
            deVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        deVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        uv7 f = uv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(uv7.V, this.h, 0, bool, bool);
        bm.g3(new cc2(this, (byte) 2), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.p6));
        hashSet.add(Integer.valueOf(gyb.o6));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.a9));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    public final /* synthetic */ void b0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final /* synthetic */ void c0(de[] deVarArr, TLRPC.Chat chat, jj5 jj5Var) {
        de deVar = deVarArr[0];
        if (deVar != null) {
            try {
                deVar.dismiss();
            } catch (Throwable unused) {
            }
            deVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        uv7 f = uv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(uv7.V, this.h, 0, bool, bool);
        bm.g3(new cc2(this, (byte) 1), 1000L);
        if (jj5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            jj5Var.finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.O = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131751348, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        lva a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.e = new oc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.d = c64Var;
        c64Var.b();
        this.d.setText(ki6.M0(2131747813, null));
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new qb6(1, false));
        gg9 gg9Var2 = this.b;
        mc2 mc2Var = new mc2(this, context);
        this.a = mc2Var;
        gg9Var2.setAdapter(mc2Var);
        this.b.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        frameLayout.addView(this.d, l3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        h0();
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lc2 lc2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == uv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.F) {
                this.h = chatFull;
                f0();
                h0();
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
            g0(this.n, false);
            this.n = null;
            return;
        }
        if (i != 2) {
            if (i == uv7.A1) {
                if ((-this.F) == ((Long) objArr[0]).longValue()) {
                    ir5 ir5Var = this.parentLayout;
                    if (ir5Var == null || ir5Var.getLastFragment() != this) {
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
        int i3 = oj7.w5;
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
        if (chat == null || (lc2Var = this.E) == null) {
            return;
        }
        if (!this.Q) {
            lc2Var.setJoinRequest(chat.join_request);
        }
        if (this.P) {
            return;
        }
        this.E.setJoinToSend(chat.join_to_send);
    }

    public final void e0(TLRPC.Chat chat, jj5 jj5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!bf2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new l92(this, jj5Var, b), null);
            return;
        }
        de[] deVarArr = {jj5Var == null ? new de(3, null, getParentActivity()) : null};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = oj7.i1(this.f);
        tL_channels_setDiscussionGroup.group = oj7.i1(chat);
        bm.g3(new dc2(this, deVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new jv0((Object) this, (Object) deVarArr, (Object) chat, (Object) jj5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void f0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            lva lvaVar = this.c;
            if (lvaVar != null) {
                lvaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new tf(this, (byte) 13));
        }
    }

    public final void g0(TLRPC.Chat chat, boolean z) {
        String a0;
        TLRPC.ChatFull N0 = getMessagesController().N0(chat.id);
        byte b = 0;
        if (N0 == null) {
            if (z) {
                getMessagesController().e3(0, chat.id, true);
                this.n = chat;
                this.r = new de(3, null, getParentActivity());
                bm.g3(new cc2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        izb.X(textView, gyb.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((ki6.a0 ? 5 : 3) | 48);
        if (bf2.t0(chat)) {
            boolean t0 = bf2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? ki6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751337, str, chat2.title) : ki6.a0("DiscussionLinkGroupPublicAlert", null, 2131751336, str, chat2.title);
        } else {
            a0 = ki6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751335, chat.title, this.f.title);
        }
        if (N0.hidden_prehistory) {
            StringBuilder m = o40.m(a0, "\n\n");
            m.append(ki6.M0(2131751338, null));
            a0 = m.toString();
        }
        textView.setText(bm.V2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.s(bm.M(12.0f));
        mf0 mf0Var = new mf0(getParentActivity());
        mf0Var.setRoundRadius(bm.M(20.0f));
        frameLayout.addView(mf0Var, l3f.d(40, 40.0f, (ki6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        zu2.s(textView2, gyb.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((ki6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = ki6.a0;
        frameLayout.addView(textView2, l3f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, l3f.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        ad0Var.p(chat);
        mf0Var.g(chat, ad0Var);
        alertDialog$Builder.j(ki6.M0(2131751339, null), new cf((Object) this, (Object) N0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        showDialog(alertDialog$Builder.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 0);
        arrayList.add(new kzb(this.b, 0, new Class[]{hq6.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, gyb.s6));
        arrayList.add(new kzb(this.b, 0, new Class[]{hq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, gyb.h6));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0() {
        int i;
        TLRPC.Chat chat;
        mc2 mc2Var;
        lva lvaVar;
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
            mc2Var = this.a;
            if (mc2Var != null) {
                mc2Var.f();
            }
            lvaVar = this.c;
            if (lvaVar == null) {
                lvaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!bf2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.N;
            this.N = i5 + 1;
            this.L = i5;
        }
        mc2Var = this.a;
        if (mc2Var != null) {
        }
        lvaVar = this.c;
        if (lvaVar == null) {
        }
    }

    public final void i0() {
        int hiddenChildCount;
        View Y;
        try {
            if (this.b != null) {
                int v0 = gyb.v0(null, gyb.s6, false);
                int v02 = gyb.v0(null, gyb.h6, false);
                if (this.R && v0 == this.S && v02 == this.T) {
                    return;
                }
                this.R = true;
                this.S = v0;
                this.T = v02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.b.getChildCount();
                    } else {
                        gg9 gg9Var = this.b;
                        hiddenChildCount = i == 1 ? gg9Var.getHiddenChildCount() : i == 2 ? gg9Var.getCachedChildCount() : gg9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Y = this.b.getChildAt(i2);
                        } else {
                            gg9 gg9Var2 = this.b;
                            Y = i == 1 ? gg9Var2.Y(i2) : i == 2 ? gg9Var2.R(i2) : gg9Var2.Q(i2);
                        }
                        if (Y instanceof hq6) {
                            hq6 hq6Var = (hq6) Y;
                            hq6Var.P = true;
                            hq6Var.I = v0;
                            hq6Var.J = v02;
                            if (i != 0) {
                                ((hq6) Y).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, uv7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, uv7.A1);
        f0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, uv7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, uv7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        mc2 mc2Var = this.a;
        if (mc2Var != null) {
            mc2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
