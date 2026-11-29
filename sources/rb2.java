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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rb2 extends e implements kp7 {
    public nb2 E;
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
    public ob2 a;
    public u99 b;
    public moa c;
    public g44 d;
    public qb2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public ie r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final /* synthetic */ void Z(ie[] ieVarArr) {
        try {
            ieVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        ieVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        op7 f = op7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(op7.T, this.h, 0, bool, bool);
        hm.d3(new eb2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(brb.v6));
        hashSet.add(Integer.valueOf(brb.u6));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final /* synthetic */ void b0(ie[] ieVarArr, TLRPC.Chat chat, re5 re5Var) {
        ie ieVar = ieVarArr[0];
        if (ieVar != null) {
            try {
                ieVar.dismiss();
            } catch (Throwable unused) {
            }
            ieVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        op7 f = op7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(op7.T, this.h, 0, bool, bool);
        hm.d3(new eb2(this, (byte) 1), 1000L);
        if (re5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            re5Var.finishFragment();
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
        this.simpleActionBar.setTitle(nd6.M0(2131751322, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 26));
        moa a = this.simpleActionBar.v().a(0, R.drawable.outline_header_search);
        a.N();
        a.C0 = new q20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.e = new qb2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.d = g44Var;
        g44Var.b();
        this.d.setText(nd6.M0(2131747866, null));
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new v66(1, false));
        u99 u99Var2 = this.b;
        ob2 ob2Var = new ob2(this, context);
        this.a = ob2Var;
        u99Var2.setAdapter(ob2Var);
        this.b.setVerticalScrollbarPosition(nd6.a0 ? 1 : 2);
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        frameLayout.addView(this.d, dve.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 11));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, re5 re5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!de2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new t82(this, re5Var, b), null);
            return;
        }
        ie[] ieVarArr = {re5Var == null ? new ie(3, null, getParentActivity()) : null};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = ye7.j1(this.f);
        tL_channels_setDiscussionGroup.group = ye7.j1(chat);
        hm.d3(new fb2(this, ieVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new av0((Object) this, (Object) ieVarArr, (Object) chat, (Object) re5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nb2 nb2Var;
        TLRPC.Chat N0;
        TLRPC.Chat chat = null;
        if (i == op7.T) {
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
            if (i == op7.y1) {
                if ((-this.F) == ((Long) objArr[0]).longValue()) {
                    qm5 qm5Var = this.parentLayout;
                    if (qm5Var == null || qm5Var.getLastFragment() != this) {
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
        int i3 = ye7.t5;
        if ((intValue & TLObject.FLAG_13) == 0 || this.f == null) {
            return;
        }
        TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.f.id));
        if (N02 != null) {
            this.f = N02;
        }
        if (this.w.size() > 0 && (N0 = getMessagesController().N0(Long.valueOf(((TLRPC.Chat) this.w.get(0)).id))) != null) {
            this.w.set(0, N0);
        }
        if (!this.s) {
            chat = this.f;
        } else if (this.w.size() > 0) {
            chat = (TLRPC.Chat) this.w.get(0);
        }
        if (chat == null || (nb2Var = this.E) == null) {
            return;
        }
        if (!this.Q) {
            nb2Var.setJoinRequest(chat.join_request);
        }
        if (this.P) {
            return;
        }
        this.E.setJoinToSend(chat.join_to_send);
    }

    public final void e0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.h.linked_chat_id));
            if (N0 != null) {
                this.w.add(N0);
            }
            moa moaVar = this.c;
            if (moaVar != null) {
                moaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new zf(this, (byte) 13));
        }
    }

    public final void f0(TLRPC.Chat chat, boolean z) {
        String a0;
        TLRPC.ChatFull O0 = getMessagesController().O0(chat.id);
        byte b = 0;
        if (O0 == null) {
            if (z) {
                getMessagesController().f3(0, chat.id, true);
                this.n = chat;
                this.r = new ie(3, null, getParentActivity());
                hm.d3(new eb2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        asb.X(textView, brb.j5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((nd6.a0 ? 5 : 3) | 48);
        if (de2.t0(chat)) {
            boolean t0 = de2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? nd6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751311, str, chat2.title) : nd6.a0("DiscussionLinkGroupPublicAlert", null, 2131751310, str, chat2.title);
        } else {
            a0 = nd6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751309, chat.title, this.f.title);
        }
        if (O0.hidden_prehistory) {
            StringBuilder l = b10.l(a0, "\n\n");
            l.append(nd6.M0(2131751312, null));
            a0 = l.toString();
        }
        textView.setText(hm.S2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.s(hm.L(12.0f));
        df0 df0Var = new df0(getParentActivity());
        df0Var.setRoundRadius(hm.L(20.0f));
        frameLayout.addView(df0Var, dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        te4.w(textView2, brb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((nd6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = nd6.a0;
        frameLayout.addView(textView2, dve.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        rc0Var.p(chat);
        df0Var.g(chat, rc0Var);
        alertDialog$Builder.j(nd6.M0(2131751313, null), new jf((Object) this, (Object) O0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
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
        ob2 ob2Var;
        moa moaVar;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z = this.s;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.F));
        this.f = N0;
        if (N0 == null) {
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
            ob2Var = this.a;
            if (ob2Var != null) {
                ob2Var.f();
            }
            moaVar = this.c;
            if (moaVar == null) {
                moaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!de2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.N;
            this.N = i5 + 1;
            this.L = i5;
        }
        ob2Var = this.a;
        if (ob2Var != null) {
        }
        moaVar = this.c;
        if (moaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ib2 ib2Var = new ib2(this, (byte) 0);
        arrayList.add(new csb(this.b, 0, new Class[]{ll6.class}, new String[]{"statusColor"}, (Drawable[]) null, ib2Var, brb.y6));
        arrayList.add(new csb(this.b, 0, new Class[]{ll6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ib2Var, brb.n6));
        return arrayList;
    }

    public final void h0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.b != null) {
                int w0 = brb.w0(null, brb.y6, false);
                int w02 = brb.w0(null, brb.n6, false);
                if (this.R && w0 == this.S && w02 == this.T) {
                    return;
                }
                this.R = true;
                this.S = w0;
                this.T = w02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.b.getChildCount();
                    } else {
                        u99 u99Var = this.b;
                        hiddenChildCount = i == 1 ? u99Var.getHiddenChildCount() : i == 2 ? u99Var.getCachedChildCount() : u99Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.b.getChildAt(i2);
                        } else {
                            u99 u99Var2 = this.b;
                            X = i == 1 ? u99Var2.X(i2) : i == 2 ? u99Var2.Q(i2) : u99Var2.P(i2);
                        }
                        if (X instanceof ll6) {
                            ll6 ll6Var = (ll6) X;
                            ll6Var.P = true;
                            ll6Var.I = w0;
                            ll6Var.J = w02;
                            if (i != 0) {
                                ((ll6) X).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, op7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, op7.y1);
        e0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ob2 ob2Var = this.a;
        if (ob2Var != null) {
            ob2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
