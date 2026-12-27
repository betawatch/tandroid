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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class le2 extends e implements a38 {
    public he2 H;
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
    public ie2 a;
    public oo9 b;
    public u4b c;
    public w94 d;
    public ke2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public df r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.p6));
        hashSet.add(Integer.valueOf(ord.o6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.a9));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        u4b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.e = new ke2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        w94 w94Var = new w94(context, null);
        this.d = w94Var;
        w94Var.b();
        this.d.setText(qo6.M0(2131747736, null));
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new xh6(1, false));
        oo9 oo9Var2 = this.b;
        ie2 ie2Var = new ie2(this, context);
        this.a = ie2Var;
        oo9Var2.setAdapter(ie2Var);
        this.b.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        frameLayout.addView(this.d, tzg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        o0();
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        he2 he2Var;
        TLRPC.Chat O0;
        TLRPC.Chat chat = null;
        if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.I) {
                this.h = chatFull;
                m0();
                o0();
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
            n0(this.n, false);
            this.n = null;
            return;
        }
        if (i != 2) {
            if (i == e38.A1) {
                if ((-this.I) == ((Long) objArr[0]).longValue()) {
                    yw5 yw5Var = this.parentLayout;
                    if (yw5Var == null || yw5Var.getLastFragment() != this) {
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
        int i3 = kq7.A5;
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
        if (chat == null || (he2Var = this.H) == null) {
            return;
        }
        if (!this.T) {
            he2Var.setJoinRequest(chat.join_request);
        }
        if (this.S) {
            return;
        }
        this.H.setJoinToSend(chat.join_to_send);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 0);
        arrayList.add(new ssd(this.b, 0, new Class[]{sw6.class}, new String[]{"statusColor"}, (Drawable[]) null, be2Var, ord.s6));
        arrayList.add(new ssd(this.b, 0, new Class[]{sw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        return arrayList;
    }

    public final /* synthetic */ void h0(df[] dfVarArr) {
        try {
            dfVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        dfVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        e38 f = e38.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(e38.V, this.h, 0, bool, bool);
        an.i3(new yd2(this, (byte) 2), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    public final /* synthetic */ void i0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(df[] dfVarArr, TLRPC.Chat chat, ap5 ap5Var) {
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            try {
                dfVar.dismiss();
            } catch (Throwable unused) {
            }
            dfVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        e38 f = e38.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(e38.V, this.h, 0, bool, bool);
        an.i3(new yd2(this, (byte) 1), 1000L);
        if (ap5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            ap5Var.finishFragment();
        }
    }

    public final /* synthetic */ void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0(TLRPC.Chat chat, ap5 ap5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!yg2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new eb2(this, ap5Var, b), null);
            return;
        }
        df[] dfVarArr = {ap5Var == null ? new df(3, null, getParentActivity()) : null};
        jzc jzcVar = new jzc();
        jzcVar.broadcast = kq7.k1(this.f);
        jzcVar.group = kq7.k1(chat);
        an.i3(new zd2(this, dfVarArr, getConnectionsManager().sendRequest(jzcVar, new rw0((Object) this, (Object) dfVarArr, (Object) chat, (Object) ap5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void m0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            u4b u4bVar = this.c;
            if (u4bVar != null) {
                u4bVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new asc((byte) 11), new sg(this, (byte) 13));
        }
    }

    public final void n0(TLRPC.Chat chat, boolean z) {
        String a0;
        TLRPC.ChatFull P0 = getMessagesController().P0(chat.id);
        byte b = 0;
        if (P0 == null) {
            if (z) {
                getMessagesController().j3(0, chat.id, true);
                this.n = chat;
                this.r = new df(3, null, getParentActivity());
                an.i3(new yd2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        qsd.X(textView, ord.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((qo6.a0 ? 5 : 3) | 48);
        if (yg2.t0(chat)) {
            boolean t0 = yg2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? qo6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, chat2.title) : qo6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, chat2.title);
        } else {
            a0 = qo6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, chat.title, this.f.title);
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = w50.l(a0, "\n\n");
            l.append(qo6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(an.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        je0 je0Var = new je0((krd) null);
        je0Var.s(an.M(12.0f));
        vg0 vg0Var = new vg0(getParentActivity());
        vg0Var.setRoundRadius(an.M(20.0f));
        frameLayout.addView(vg0Var, tzg.d(40, 40.0f, (qo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        kl4.w(textView2, ord.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((qo6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = qo6.a0;
        frameLayout.addView(textView2, tzg.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        je0Var.p(chat);
        vg0Var.g(chat, je0Var);
        alertDialog$Builder.j(qo6.M0(2131751303, null), new dg((Object) this, (Object) P0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        showDialog(alertDialog$Builder.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0() {
        int i;
        TLRPC.Chat chat;
        ie2 ie2Var;
        u4b u4bVar;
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
            ie2Var = this.a;
            if (ie2Var != null) {
                ie2Var.f();
            }
            u4bVar = this.c;
            if (u4bVar == null) {
                u4bVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!yg2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.O = i5;
        }
        ie2Var = this.a;
        if (ie2Var != null) {
        }
        u4bVar = this.c;
        if (u4bVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, e38.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, e38.A1);
        m0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ie2 ie2Var = this.a;
        if (ie2Var != null) {
            ie2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            p0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.b != null) {
                int v0 = ord.v0(null, ord.s6, false);
                int v02 = ord.v0(null, ord.h6, false);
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
                        oo9 oo9Var = this.b;
                        hiddenChildCount = i == 1 ? oo9Var.getHiddenChildCount() : i == 2 ? oo9Var.getCachedChildCount() : oo9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.b.getChildAt(i2);
                        } else {
                            oo9 oo9Var2 = this.b;
                            Z = i == 1 ? oo9Var2.Z(i2) : i == 2 ? oo9Var2.S(i2) : oo9Var2.R(i2);
                        }
                        if (Z instanceof sw6) {
                            sw6 sw6Var = (sw6) Z;
                            sw6Var.S = true;
                            sw6Var.L = v0;
                            sw6Var.M = v02;
                            if (i != 0) {
                                ((sw6) Z).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
