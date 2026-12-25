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
import org.telegram.tlgen.TLMethod_channels_getGroupsForDiscussion;
import org.telegram.tlgen.TLMethod_channels_setDiscussionGroup;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class se2 extends e implements r28 {
    public oe2 H;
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
    public pe2 a;
    public un9 b;
    public c4b c;
    public aa4 d;
    public re2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public ef r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.p6));
        hashSet.add(Integer.valueOf(d7c.o6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.a9));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        c4b a = this.simpleActionBar.F().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new j40(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.e = new re2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.d = aa4Var;
        aa4Var.b();
        this.d.setText(uo6.M0(2131747736, null));
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new bi6(1, false));
        un9 un9Var2 = this.b;
        pe2 pe2Var = new pe2(this, context);
        this.a = pe2Var;
        un9Var2.setAdapter(pe2Var);
        this.b.setVerticalScrollbarPosition(uo6.a0 ? 1 : 2);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        frameLayout.addView(this.d, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        n0();
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oe2 oe2Var;
        TLRPC.Chat O0;
        TLRPC.Chat chat = null;
        if (i == v28.V) {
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
            if (i == v28.A1) {
                if ((-this.I) == ((Long) objArr[0]).longValue()) {
                    dx5 dx5Var = this.parentLayout;
                    if (dx5Var == null || dx5Var.getLastFragment() != this) {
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
        int i3 = cq7.A5;
        if ((intValue & TLObject.FLAG_13) == 0 || this.f == null) {
            return;
        }
        TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.f.id));
        if (O02 != null) {
            this.f = O02;
        }
        if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((TLRPC.Chat) this.w.get(0)).id))) != null) {
            this.w.set(0, O0);
        }
        if (!this.s) {
            chat = this.f;
        } else if (this.w.size() > 0) {
            chat = (TLRPC.Chat) this.w.get(0);
        }
        if (chat == null || (oe2Var = this.H) == null) {
            return;
        }
        if (!this.T) {
            oe2Var.setJoinRequest(chat.join_request);
        }
        if (this.S) {
            return;
        }
        this.H.setJoinToSend(chat.join_to_send);
    }

    public final /* synthetic */ void g0(ef[] efVarArr) {
        try {
            efVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        efVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        v28 f = v28.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(v28.V, this.h, 0, bool, bool);
        cn.h3(new fe2(this, (byte) 2), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ie2 ie2Var = new ie2(this, (byte) 0);
        arrayList.add(new h8c(this.b, 0, new Class[]{ww6.class}, new String[]{"statusColor"}, (Drawable[]) null, ie2Var, d7c.s6));
        arrayList.add(new h8c(this.b, 0, new Class[]{ww6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ie2Var, d7c.h6));
        return arrayList;
    }

    public final /* synthetic */ void h0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final /* synthetic */ void i0(ef[] efVarArr, TLRPC.Chat chat, fp5 fp5Var) {
        ef efVar = efVarArr[0];
        if (efVar != null) {
            try {
                efVar.dismiss();
            } catch (Throwable unused) {
            }
            efVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        v28 f = v28.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(v28.V, this.h, 0, bool, bool);
        cn.h3(new fe2(this, (byte) 1), 1000L);
        if (fp5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            fp5Var.finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void k0(TLRPC.Chat chat, fp5 fp5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!fh2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new jb2(this, fp5Var, b), null);
            return;
        }
        ef[] efVarArr = {fp5Var == null ? new ef(3, null, getParentActivity()) : null};
        TLMethod_channels_setDiscussionGroup tLMethod_channels_setDiscussionGroup = new TLMethod_channels_setDiscussionGroup();
        tLMethod_channels_setDiscussionGroup.broadcast = cq7.k1(this.f);
        tLMethod_channels_setDiscussionGroup.group = cq7.k1(chat);
        cn.h3(new ge2(this, efVarArr, getConnectionsManager().sendRequest(tLMethod_channels_setDiscussionGroup, new vw0((Object) this, (Object) efVarArr, (Object) chat, (Object) fp5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void l0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            c4b c4bVar = this.c;
            if (c4bVar != null) {
                c4bVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLMethod_channels_getGroupsForDiscussion(), new ug(this, (byte) 13));
        }
    }

    public final void m0(TLRPC.Chat chat, boolean z) {
        String a0;
        TLRPC.ChatFull P0 = getMessagesController().P0(chat.id);
        byte b = 0;
        if (P0 == null) {
            if (z) {
                getMessagesController().j3(0, chat.id, true);
                this.n = chat;
                this.r = new ef(3, null, getParentActivity());
                cn.h3(new fe2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        f8c.X(textView, d7c.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((uo6.a0 ? 5 : 3) | 48);
        if (fh2.t0(chat)) {
            boolean t0 = fh2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? uo6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, chat2.title) : uo6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, chat2.title);
        } else {
            a0 = uo6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, chat.title, this.f.title);
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = y50.l(a0, "\n\n");
            l.append(uo6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(cn.W2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        le0 le0Var = new le0((z6c) null);
        le0Var.s(cn.M(12.0f));
        yg0 yg0Var = new yg0(getParentActivity());
        yg0Var.setRoundRadius(cn.M(20.0f));
        frameLayout.addView(yg0Var, eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        pl4.w(textView2, d7c.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((uo6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = uo6.a0;
        frameLayout.addView(textView2, eff.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        le0Var.p(chat);
        yg0Var.g(chat, le0Var);
        alertDialog$Builder.j(uo6.M0(2131751303, null), new eg((Object) this, (Object) P0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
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
        pe2 pe2Var;
        c4b c4bVar;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z = this.s;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.I));
        this.f = O0;
        if (O0 == null) {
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
            pe2Var = this.a;
            if (pe2Var != null) {
                pe2Var.f();
            }
            c4bVar = this.c;
            if (c4bVar == null) {
                c4bVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!fh2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.O = i5;
        }
        pe2Var = this.a;
        if (pe2Var != null) {
        }
        c4bVar = this.c;
        if (c4bVar == null) {
        }
    }

    public final void o0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.b != null) {
                int v0 = d7c.v0(null, d7c.s6, false);
                int v02 = d7c.v0(null, d7c.h6, false);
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
                        un9 un9Var = this.b;
                        hiddenChildCount = i == 1 ? un9Var.getHiddenChildCount() : i == 2 ? un9Var.getCachedChildCount() : un9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.b.getChildAt(i2);
                        } else {
                            un9 un9Var2 = this.b;
                            Z = i == 1 ? un9Var2.Z(i2) : i == 2 ? un9Var2.S(i2) : un9Var2.R(i2);
                        }
                        if (Z instanceof ww6) {
                            ww6 ww6Var = (ww6) Z;
                            ww6Var.S = true;
                            ww6Var.L = v0;
                            ww6Var.M = v02;
                            if (i != 0) {
                                ((ww6) Z).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, v28.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v28.A1);
        l0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pe2 pe2Var = this.a;
        if (pe2Var != null) {
            pe2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            o0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
