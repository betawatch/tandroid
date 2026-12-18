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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sd2 extends e implements r18 {
    public od2 H;
    public long I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public pd2 a;
    public bn9 b;
    public g3b c;
    public v84 d;
    public rd2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public ee r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.p6));
        hashSet.add(Integer.valueOf(j6c.o6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.a9));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131751348, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        g3b a = this.simpleActionBar.C().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new i30(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.e = new rd2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v84 v84Var = new v84(context, null);
        this.d = v84Var;
        v84Var.b();
        this.d.setText(on6.M0(2131747777, null));
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new ug6(1, false));
        bn9 bn9Var2 = this.b;
        pd2 pd2Var = new pd2(this, context);
        this.a = pd2Var;
        bn9Var2.setAdapter(pd2Var);
        this.b.setVerticalScrollbarPosition(on6.a0 ? 1 : 2);
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        frameLayout.addView(this.d, zdf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 10));
        n0();
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        od2 od2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.I) {
                this.h = chatFull;
                l0();
                n0();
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
            m0(this.n, false);
            this.n = null;
            return;
        }
        if (i != 2) {
            if (i == v18.A1) {
                if ((-this.I) == ((Long) objArr[0]).longValue()) {
                    aw5 aw5Var = this.parentLayout;
                    if (aw5Var == null || aw5Var.getLastFragment() != this) {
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
        int i3 = ep7.z5;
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
        if (chat == null || (od2Var = this.H) == null) {
            return;
        }
        if (!this.T) {
            od2Var.setJoinRequest(chat.join_request);
        }
        if (this.S) {
            return;
        }
        this.H.setJoinToSend(chat.join_to_send);
    }

    public final /* synthetic */ void g0(ee[] eeVarArr) {
        try {
            eeVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        eeVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        v18 f = v18.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(v18.V, this.h, 0, bool, bool);
        cm.g3(new fd2(this, (byte) 2), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 0);
        arrayList.add(new o7c(this.b, 0, new Class[]{ov6.class}, new String[]{"statusColor"}, (Drawable[]) null, id2Var, j6c.s6));
        arrayList.add(new o7c(this.b, 0, new Class[]{ov6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
        return arrayList;
    }

    public final /* synthetic */ void h0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final /* synthetic */ void i0(ee[] eeVarArr, TLRPC.Chat chat, co5 co5Var) {
        ee eeVar = eeVarArr[0];
        if (eeVar != null) {
            try {
                eeVar.dismiss();
            } catch (Throwable unused) {
            }
            eeVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        v18 f = v18.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(v18.V, this.h, 0, bool, bool);
        cm.g3(new fd2(this, (byte) 1), 1000L);
        if (co5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            co5Var.finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void k0(TLRPC.Chat chat, co5 co5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!dg2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new oa2(this, co5Var, b), null);
            return;
        }
        ee[] eeVarArr = {co5Var == null ? new ee(3, null, getParentActivity()) : null};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = ep7.i1(this.f);
        tL_channels_setDiscussionGroup.group = ep7.i1(chat);
        cm.g3(new gd2(this, eeVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new xv0((Object) this, (Object) eeVarArr, (Object) chat, (Object) co5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void l0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            g3b g3bVar = this.c;
            if (g3bVar != null) {
                g3bVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new uf(this, (byte) 13));
        }
    }

    public final void m0(TLRPC.Chat chat, boolean z) {
        String a0;
        TLRPC.ChatFull N0 = getMessagesController().N0(chat.id);
        byte b = 0;
        if (N0 == null) {
            if (z) {
                getMessagesController().e3(0, chat.id, true);
                this.n = chat;
                this.r = new ee(3, null, getParentActivity());
                cm.g3(new fd2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        m7c.X(textView, j6c.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((on6.a0 ? 5 : 3) | 48);
        if (dg2.t0(chat)) {
            boolean t0 = dg2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? on6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751337, str, chat2.title) : on6.a0("DiscussionLinkGroupPublicAlert", null, 2131751336, str, chat2.title);
        } else {
            a0 = on6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751335, chat.title, this.f.title);
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = y40.l(a0, "\n\n");
            l.append(on6.M0(2131751338, null));
            a0 = l.toString();
        }
        textView.setText(cm.V2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.s(cm.M(12.0f));
        xf0 xf0Var = new xf0(getParentActivity());
        xf0Var.setRoundRadius(cm.M(20.0f));
        frameLayout.addView(xf0Var, zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        nk4.w(textView2, j6c.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((on6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = on6.a0;
        frameLayout.addView(textView2, zdf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        ld0Var.p(chat);
        xf0Var.g(chat, ld0Var);
        alertDialog$Builder.j(on6.M0(2131751339, null), new df((Object) this, (Object) N0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        showDialog(alertDialog$Builder.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0() {
        int i;
        TLRPC.Chat chat;
        pd2 pd2Var;
        g3b g3bVar;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z = this.s;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.I));
        this.f = M0;
        if (M0 == null) {
            return;
        }
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        int i2 = 1;
        this.Q = 1;
        if (z) {
            if (this.h.linked_chat_id == 0) {
                this.Q = 2;
                this.J = 1;
                i2 = 2;
            }
            this.K = i2;
            i = this.w.size() + i2;
            this.Q = i;
            this.L = i;
            if (this.h.linked_chat_id != 0) {
                int i3 = i + 1;
                this.Q = i3;
                this.J = i;
                i = i3;
            }
        } else {
            this.K = 1;
            int size = this.w.size();
            int i4 = 1 + size;
            this.L = i4;
            i = 2 + size;
            this.Q = i;
            this.J = i4;
        }
        this.Q = i + 1;
        this.N = i;
        if (z) {
            if (this.w.size() > 0 && this.h.linked_chat_id != 0) {
                chat = (TLRPC.Chat) this.w.get(0);
            }
            pd2Var = this.a;
            if (pd2Var != null) {
                pd2Var.f();
            }
            g3bVar = this.c;
            if (g3bVar == null) {
                g3bVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!dg2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.O = i5;
        }
        pd2Var = this.a;
        if (pd2Var != null) {
        }
        g3bVar = this.c;
        if (g3bVar == null) {
        }
    }

    public final void o0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.b != null) {
                int v0 = j6c.v0(null, j6c.s6, false);
                int v02 = j6c.v0(null, j6c.h6, false);
                if (this.U && v0 == this.V && v02 == this.W) {
                    return;
                }
                this.U = true;
                this.V = v0;
                this.W = v02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.b.getChildCount();
                    } else {
                        bn9 bn9Var = this.b;
                        hiddenChildCount = i == 1 ? bn9Var.getHiddenChildCount() : i == 2 ? bn9Var.getCachedChildCount() : bn9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.b.getChildAt(i2);
                        } else {
                            bn9 bn9Var2 = this.b;
                            Z = i == 1 ? bn9Var2.Z(i2) : i == 2 ? bn9Var2.S(i2) : bn9Var2.R(i2);
                        }
                        if (Z instanceof ov6) {
                            ov6 ov6Var = (ov6) Z;
                            ov6Var.S = true;
                            ov6Var.L = v0;
                            ov6Var.M = v02;
                            if (i != 0) {
                                ((ov6) Z).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, v18.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v18.A1);
        l0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pd2 pd2Var = this.a;
        if (pd2Var != null) {
            pd2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            o0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
