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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kc2 extends e implements nu7 {
    public gc2 E;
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
    public hc2 a;
    public ye9 b;
    public xta c;
    public l54 d;
    public jc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public ce r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final /* synthetic */ void a0(ce[] ceVarArr) {
        try {
            ceVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        ceVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        ru7 f = ru7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ru7.V, this.h, 0, bool, bool);
        am.g3(new xb2(this, (byte) 2), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.v6));
        hashSet.add(Integer.valueOf(jwb.u6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.g9));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final /* synthetic */ void b0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final /* synthetic */ void c0(ce[] ceVarArr, TLRPC.Chat chat, ji5 ji5Var) {
        ce ceVar = ceVarArr[0];
        if (ceVar != null) {
            try {
                ceVar.dismiss();
            } catch (Throwable unused) {
            }
            ceVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        ru7 f = ru7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ru7.V, this.h, 0, bool, bool);
        am.g3(new xb2(this, (byte) 1), 1000L);
        if (ji5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            ji5Var.finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.O = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131751348, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 26));
        xta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.e = new jc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.d = l54Var;
        l54Var.b();
        this.d.setText(jh6.M0(2131747829, null));
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new pa6(1, false));
        ye9 ye9Var2 = this.b;
        hc2 hc2Var = new hc2(this, context);
        this.a = hc2Var;
        ye9Var2.setAdapter(hc2Var);
        this.b.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        frameLayout.addView(this.d, b1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        h0();
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gc2 gc2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == ru7.V) {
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
            if (i == ru7.A1) {
                if ((-this.F) == ((Long) objArr[0]).longValue()) {
                    iq5 iq5Var = this.parentLayout;
                    if (iq5Var == null || iq5Var.getLastFragment() != this) {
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
        int i3 = li7.w5;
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
        if (chat == null || (gc2Var = this.E) == null) {
            return;
        }
        if (!this.Q) {
            gc2Var.setJoinRequest(chat.join_request);
        }
        if (this.P) {
            return;
        }
        this.E.setJoinToSend(chat.join_to_send);
    }

    public final void e0(TLRPC.Chat chat, ji5 ji5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!ve2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new l92(this, ji5Var, b), null);
            return;
        }
        ce[] ceVarArr = {ji5Var == null ? new ce(3, null, getParentActivity()) : null};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = li7.i1(this.f);
        tL_channels_setDiscussionGroup.group = li7.i1(chat);
        am.g3(new yb2(this, ceVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new jv0((Object) this, (Object) ceVarArr, (Object) chat, (Object) ji5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void f0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            xta xtaVar = this.c;
            if (xtaVar != null) {
                xtaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new sf(this, (byte) 13));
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
                this.r = new ce(3, null, getParentActivity());
                am.g3(new xb2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        hxb.X(textView, jwb.j5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((jh6.a0 ? 5 : 3) | 48);
        if (ve2.t0(chat)) {
            boolean t0 = ve2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? jh6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751337, str, chat2.title) : jh6.a0("DiscussionLinkGroupPublicAlert", null, 2131751336, str, chat2.title);
        } else {
            a0 = jh6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751335, chat.title, this.f.title);
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = j10.l(a0, "\n\n");
            l.append(jh6.M0(2131751338, null));
            a0 = l.toString();
        }
        textView.setText(am.V2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.s(am.M(12.0f));
        lf0 lf0Var = new lf0(getParentActivity());
        lf0Var.setRoundRadius(am.M(20.0f));
        frameLayout.addView(lf0Var, b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        ah4.w(textView2, jwb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((jh6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = jh6.a0;
        frameLayout.addView(textView2, b1f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        zc0Var.p(chat);
        lf0Var.g(chat, zc0Var);
        alertDialog$Builder.j(jh6.M0(2131751339, null), new bf((Object) this, (Object) N0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        showDialog(alertDialog$Builder.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 0);
        arrayList.add(new jxb(this.b, 0, new Class[]{ip6.class}, new String[]{"statusColor"}, (Drawable[]) null, ac2Var, jwb.y6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ip6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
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
        hc2 hc2Var;
        xta xtaVar;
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
            hc2Var = this.a;
            if (hc2Var != null) {
                hc2Var.f();
            }
            xtaVar = this.c;
            if (xtaVar == null) {
                xtaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!ve2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.N;
            this.N = i5 + 1;
            this.L = i5;
        }
        hc2Var = this.a;
        if (hc2Var != null) {
        }
        xtaVar = this.c;
        if (xtaVar == null) {
        }
    }

    public final void i0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.b != null) {
                int x0 = jwb.x0(null, jwb.y6, false);
                int x02 = jwb.x0(null, jwb.n6, false);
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
                        ye9 ye9Var = this.b;
                        hiddenChildCount = i == 1 ? ye9Var.getHiddenChildCount() : i == 2 ? ye9Var.getCachedChildCount() : ye9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.b.getChildAt(i2);
                        } else {
                            ye9 ye9Var2 = this.b;
                            X = i == 1 ? ye9Var2.X(i2) : i == 2 ? ye9Var2.Q(i2) : ye9Var2.P(i2);
                        }
                        if (X instanceof ip6) {
                            ip6 ip6Var = (ip6) X;
                            ip6Var.P = true;
                            ip6Var.I = x0;
                            ip6Var.J = x02;
                            if (i != 0) {
                                ((ip6) X).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ru7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ru7.A1);
        f0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ru7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hc2 hc2Var = this.a;
        if (hc2Var != null) {
            hc2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
