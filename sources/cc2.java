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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cc2 extends e implements as7 {
    public yb2 E;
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
    public zb2 a;
    public mc9 b;
    public ira c;
    public e54 d;
    public bc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public pd r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final /* synthetic */ void Z(pd[] pdVarArr) {
        try {
            pdVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        pdVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        es7 f = es7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(es7.T, this.h, 0, bool, bool);
        ol.e3(new pb2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(xtb.v6));
        hashSet.add(Integer.valueOf(xtb.u6));
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.g9));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    public final /* synthetic */ void b0(pd[] pdVarArr, TLRPC.Chat chat, sg5 sg5Var) {
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            try {
                pdVar.dismiss();
            } catch (Throwable unused) {
            }
            pdVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        es7 f = es7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(es7.T, this.h, 0, bool, bool);
        ol.e3(new pb2(this, (byte) 1), 1000L);
        if (sg5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            sg5Var.finishFragment();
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
        this.simpleActionBar.setTitle(pf6.M0(2131751346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 25));
        ira a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new o20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        this.e = new bc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.d = e54Var;
        e54Var.b();
        this.d.setText(pf6.M0(2131747885, null));
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new v86(1, false));
        mc9 mc9Var2 = this.b;
        zb2 zb2Var = new zb2(this, context);
        this.a = zb2Var;
        mc9Var2.setAdapter(zb2Var);
        this.b.setVerticalScrollbarPosition(pf6.a0 ? 1 : 2);
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        frameLayout.addView(this.d, tye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, sg5 sg5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!ne2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new e92(this, sg5Var, b), null);
            return;
        }
        pd[] pdVarArr = {sg5Var == null ? new pd(3, null, getParentActivity()) : null};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = zg7.i1(this.f);
        tL_channels_setDiscussionGroup.group = zg7.i1(chat);
        ol.e3(new qb2(this, pdVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new yu0((Object) this, (Object) pdVarArr, (Object) chat, (Object) sg5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yb2 yb2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == es7.T) {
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
            if (i == es7.y1) {
                if ((-this.F) == ((Long) objArr[0]).longValue()) {
                    ro5 ro5Var = this.parentLayout;
                    if (ro5Var == null || ro5Var.getLastFragment() != this) {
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
        int i3 = zg7.s5;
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
        if (chat == null || (yb2Var = this.E) == null) {
            return;
        }
        if (!this.Q) {
            yb2Var.setJoinRequest(chat.join_request);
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
            ira iraVar = this.c;
            if (iraVar != null) {
                iraVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new ff(this, (byte) 13));
        }
    }

    public final void f0(TLRPC.Chat chat, boolean z) {
        String a0;
        TLRPC.ChatFull N0 = getMessagesController().N0(chat.id);
        byte b = 0;
        if (N0 == null) {
            if (z) {
                getMessagesController().d3(0, chat.id, true);
                this.n = chat;
                this.r = new pd(3, null, getParentActivity());
                ol.e3(new pb2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        vub.X(textView, xtb.j5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((pf6.a0 ? 5 : 3) | 48);
        if (ne2.t0(chat)) {
            boolean t0 = ne2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? pf6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751335, str, chat2.title) : pf6.a0("DiscussionLinkGroupPublicAlert", null, 2131751334, str, chat2.title);
        } else {
            a0 = pf6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751333, chat.title, this.f.title);
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = z00.l(a0, "\n\n");
            l.append(pf6.M0(2131751336, null));
            a0 = l.toString();
        }
        textView.setText(ol.T2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.s(ol.M(12.0f));
        af0 af0Var = new af0(getParentActivity());
        af0Var.setRoundRadius(ol.M(20.0f));
        frameLayout.addView(af0Var, tye.d(40, 40.0f, (pf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        jg4.w(textView2, xtb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((pf6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = pf6.a0;
        frameLayout.addView(textView2, tye.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        oc0Var.p(chat);
        af0Var.g(chat, oc0Var);
        alertDialog$Builder.j(pf6.M0(2131751337, null), new pe((Object) this, (Object) N0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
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
        zb2 zb2Var;
        ira iraVar;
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
            zb2Var = this.a;
            if (zb2Var != null) {
                zb2Var.f();
            }
            iraVar = this.c;
            if (iraVar == null) {
                iraVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!ne2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.N;
            this.N = i5 + 1;
            this.L = i5;
        }
        zb2Var = this.a;
        if (zb2Var != null) {
        }
        iraVar = this.c;
        if (iraVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 0);
        arrayList.add(new xub(this.b, 0, new Class[]{ln6.class}, new String[]{"statusColor"}, (Drawable[]) null, sb2Var, xtb.y6));
        arrayList.add(new xub(this.b, 0, new Class[]{ln6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, xtb.n6));
        return arrayList;
    }

    public final void h0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.b != null) {
                int w0 = xtb.w0(null, xtb.y6, false);
                int w02 = xtb.w0(null, xtb.n6, false);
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
                        mc9 mc9Var = this.b;
                        hiddenChildCount = i == 1 ? mc9Var.getHiddenChildCount() : i == 2 ? mc9Var.getCachedChildCount() : mc9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.b.getChildAt(i2);
                        } else {
                            mc9 mc9Var2 = this.b;
                            X = i == 1 ? mc9Var2.X(i2) : i == 2 ? mc9Var2.Q(i2) : mc9Var2.P(i2);
                        }
                        if (X instanceof ln6) {
                            ln6 ln6Var = (ln6) X;
                            ln6Var.P = true;
                            ln6Var.I = w0;
                            ln6Var.J = w02;
                            if (i != 0) {
                                ((ln6) X).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, es7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, es7.y1);
        e0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        zb2 zb2Var = this.a;
        if (zb2Var != null) {
            zb2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
