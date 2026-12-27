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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ke2 extends e implements m28 {
    public ge2 H;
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
    public he2 a;
    public pn9 b;
    public v3b c;
    public v94 d;
    public je2 e;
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
        hashSet.add(Integer.valueOf(fqd.p6));
        hashSet.add(Integer.valueOf(fqd.o6));
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.a9));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        v3b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        this.e = new je2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v94 v94Var = new v94(context, null);
        this.d = v94Var;
        v94Var.b();
        this.d.setText(oo6.M0(2131747736, null));
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new vh6(1, false));
        pn9 pn9Var2 = this.b;
        he2 he2Var = new he2(this, context);
        this.a = he2Var;
        pn9Var2.setAdapter(he2Var);
        this.b.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        frameLayout.addView(this.d, hyg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        o0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ge2 ge2Var;
        TLRPC.Chat O0;
        TLRPC.Chat chat = null;
        if (i == q28.V) {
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
            if (i == q28.A1) {
                if ((-this.I) == ((Long) objArr[0]).longValue()) {
                    ww5 ww5Var = this.parentLayout;
                    if (ww5Var == null || ww5Var.getLastFragment() != this) {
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
        int i3 = wp7.A5;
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
        if (chat == null || (ge2Var = this.H) == null) {
            return;
        }
        if (!this.T) {
            ge2Var.setJoinRequest(chat.join_request);
        }
        if (this.S) {
            return;
        }
        this.H.setJoinToSend(chat.join_to_send);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ae2 ae2Var = new ae2(this, (byte) 0);
        arrayList.add(new jrd(this.b, 0, new Class[]{qw6.class}, new String[]{"statusColor"}, (Drawable[]) null, ae2Var, fqd.s6));
        arrayList.add(new jrd(this.b, 0, new Class[]{qw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ae2Var, fqd.h6));
        return arrayList;
    }

    public final /* synthetic */ void h0(df[] dfVarArr) {
        try {
            dfVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        dfVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        q28 f = q28.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(q28.V, this.h, 0, bool, bool);
        an.i3(new xd2(this, (byte) 2), 1000L);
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

    public final /* synthetic */ void j0(df[] dfVarArr, TLRPC.Chat chat, yo5 yo5Var) {
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            try {
                dfVar.dismiss();
            } catch (Throwable unused) {
            }
            dfVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        q28 f = q28.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(q28.V, this.h, 0, bool, bool);
        an.i3(new xd2(this, (byte) 1), 1000L);
        if (yo5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            yo5Var.finishFragment();
        }
    }

    public final /* synthetic */ void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0(TLRPC.Chat chat, yo5 yo5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!xg2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new db2(this, yo5Var, b), null);
            return;
        }
        df[] dfVarArr = {yo5Var == null ? new df(3, null, getParentActivity()) : null};
        byc bycVar = new byc();
        bycVar.broadcast = wp7.k1(this.f);
        bycVar.group = wp7.k1(chat);
        an.i3(new yd2(this, dfVarArr, getConnectionsManager().sendRequest(bycVar, new rw0((Object) this, (Object) dfVarArr, (Object) chat, (Object) yo5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void m0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            v3b v3bVar = this.c;
            if (v3bVar != null) {
                v3bVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new sqc((byte) 11), new sg(this, (byte) 13));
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
                an.i3(new xd2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        hrd.X(textView, fqd.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((oo6.a0 ? 5 : 3) | 48);
        if (xg2.t0(chat)) {
            boolean t0 = xg2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? oo6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, chat2.title) : oo6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, chat2.title);
        } else {
            a0 = oo6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, chat.title, this.f.title);
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = w50.l(a0, "\n\n");
            l.append(oo6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(an.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        je0 je0Var = new je0((bqd) null);
        je0Var.s(an.M(12.0f));
        vg0 vg0Var = new vg0(getParentActivity());
        vg0Var.setRoundRadius(an.M(20.0f));
        frameLayout.addView(vg0Var, hyg.d(40, 40.0f, (oo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        jl4.w(textView2, fqd.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((oo6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = oo6.a0;
        frameLayout.addView(textView2, hyg.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        je0Var.p(chat);
        vg0Var.g(chat, je0Var);
        alertDialog$Builder.j(oo6.M0(2131751303, null), new dg((Object) this, (Object) P0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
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
        he2 he2Var;
        v3b v3bVar;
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
            he2Var = this.a;
            if (he2Var != null) {
                he2Var.f();
            }
            v3bVar = this.c;
            if (v3bVar == null) {
                v3bVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!xg2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.O = i5;
        }
        he2Var = this.a;
        if (he2Var != null) {
        }
        v3bVar = this.c;
        if (v3bVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, q28.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, q28.A1);
        m0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, q28.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, q28.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        he2 he2Var = this.a;
        if (he2Var != null) {
            he2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            p0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void p0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.b != null) {
                int v0 = fqd.v0(null, fqd.s6, false);
                int v02 = fqd.v0(null, fqd.h6, false);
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
                        pn9 pn9Var = this.b;
                        hiddenChildCount = i == 1 ? pn9Var.getHiddenChildCount() : i == 2 ? pn9Var.getCachedChildCount() : pn9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.b.getChildAt(i2);
                        } else {
                            pn9 pn9Var2 = this.b;
                            Z = i == 1 ? pn9Var2.Z(i2) : i == 2 ? pn9Var2.S(i2) : pn9Var2.R(i2);
                        }
                        if (Z instanceof qw6) {
                            qw6 qw6Var = (qw6) Z;
                            qw6Var.S = true;
                            qw6Var.L = v0;
                            qw6Var.M = v02;
                            if (i != 0) {
                                ((qw6) Z).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
