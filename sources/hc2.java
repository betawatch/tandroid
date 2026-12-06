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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hc2 extends e implements ut7 {
    public dc2 E;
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
    public ec2 a;
    public ce9 b;
    public hta c;
    public j54 d;
    public gc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public wd r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final /* synthetic */ void Z(wd[] wdVarArr) {
        try {
            wdVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        wdVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        yt7 f = yt7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(yt7.V, this.h, 0, bool, bool);
        ul.f3(new ub2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(svb.v6));
        hashSet.add(Integer.valueOf(svb.u6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.g9));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final /* synthetic */ void b0(wd[] wdVarArr, TLRPC.Chat chat, gh5 gh5Var) {
        wd wdVar = wdVarArr[0];
        if (wdVar != null) {
            try {
                wdVar.dismiss();
            } catch (Throwable unused) {
            }
            wdVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        yt7 f = yt7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(yt7.V, this.h, 0, bool, bool);
        ul.f3(new ub2(this, (byte) 1), 1000L);
        if (gh5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            gh5Var.finishFragment();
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
        this.simpleActionBar.setTitle(fg6.M0(2131751347, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 25));
        hta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new u20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        this.e = new gc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.d = j54Var;
        j54Var.b();
        this.d.setText(fg6.M0(2131747846, null));
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new l96(1, false));
        ce9 ce9Var2 = this.b;
        ec2 ec2Var = new ec2(this, context);
        this.a = ec2Var;
        ce9Var2.setAdapter(ec2Var);
        this.b.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        frameLayout.addView(this.d, n0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, gh5 gh5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!se2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new j92(this, gh5Var, b), null);
            return;
        }
        wd[] wdVarArr = {gh5Var == null ? new wd(3, null, getParentActivity()) : null};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = qh7.i1(this.f);
        tL_channels_setDiscussionGroup.group = qh7.i1(chat);
        ul.f3(new vb2(this, wdVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new ev0((Object) this, (Object) wdVarArr, (Object) chat, (Object) gh5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dc2 dc2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == yt7.V) {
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
            if (i == yt7.A1) {
                if ((-this.F) == ((Long) objArr[0]).longValue()) {
                    fp5 fp5Var = this.parentLayout;
                    if (fp5Var == null || fp5Var.getLastFragment() != this) {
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
        int i3 = qh7.w5;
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
        if (chat == null || (dc2Var = this.E) == null) {
            return;
        }
        if (!this.Q) {
            dc2Var.setJoinRequest(chat.join_request);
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
            hta htaVar = this.c;
            if (htaVar != null) {
                htaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new nf(this, (byte) 13));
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
                this.r = new wd(3, null, getParentActivity());
                ul.f3(new ub2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        qwb.X(textView, svb.j5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((fg6.a0 ? 5 : 3) | 48);
        if (se2.t0(chat)) {
            boolean t0 = se2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? fg6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751336, str, chat2.title) : fg6.a0("DiscussionLinkGroupPublicAlert", null, 2131751335, str, chat2.title);
        } else {
            a0 = fg6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751334, chat.title, this.f.title);
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = f10.l(a0, "\n\n");
            l.append(fg6.M0(2131751337, null));
            a0 = l.toString();
        }
        textView.setText(ul.U2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.s(ul.M(12.0f));
        gf0 gf0Var = new gf0(getParentActivity());
        gf0Var.setRoundRadius(ul.M(20.0f));
        frameLayout.addView(gf0Var, n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        xg4.w(textView2, svb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((fg6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = fg6.a0;
        frameLayout.addView(textView2, n0f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        uc0Var.p(chat);
        gf0Var.g(chat, uc0Var);
        alertDialog$Builder.j(fg6.M0(2131751338, null), new we((Object) this, (Object) N0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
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
        ec2 ec2Var;
        hta htaVar;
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
            ec2Var = this.a;
            if (ec2Var != null) {
                ec2Var.f();
            }
            htaVar = this.c;
            if (htaVar == null) {
                htaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!se2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.N;
            this.N = i5 + 1;
            this.L = i5;
        }
        ec2Var = this.a;
        if (ec2Var != null) {
        }
        htaVar = this.c;
        if (htaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 0);
        arrayList.add(new swb(this.b, 0, new Class[]{co6.class}, new String[]{"statusColor"}, (Drawable[]) null, xb2Var, svb.y6));
        arrayList.add(new swb(this.b, 0, new Class[]{co6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        return arrayList;
    }

    public final void h0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.b != null) {
                int x0 = svb.x0(null, svb.y6, false);
                int x02 = svb.x0(null, svb.n6, false);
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
                        ce9 ce9Var = this.b;
                        hiddenChildCount = i == 1 ? ce9Var.getHiddenChildCount() : i == 2 ? ce9Var.getCachedChildCount() : ce9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.b.getChildAt(i2);
                        } else {
                            ce9 ce9Var2 = this.b;
                            X = i == 1 ? ce9Var2.X(i2) : i == 2 ? ce9Var2.Q(i2) : ce9Var2.P(i2);
                        }
                        if (X instanceof co6) {
                            co6 co6Var = (co6) X;
                            co6Var.P = true;
                            co6Var.I = x0;
                            co6Var.J = x02;
                            if (i != 0) {
                                ((co6) X).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, yt7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yt7.A1);
        e0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ec2 ec2Var = this.a;
        if (ec2Var != null) {
            ec2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
