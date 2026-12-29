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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ec2 extends e implements ax7 {
    public lb2 H;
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
    public n82 a;
    public ch9 b;
    public nva c;
    public h64 d;
    public u42 e;
    public bxb f;
    public dxb h;
    public bxb n;
    public ze r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.p6));
        hashSet.add(Integer.valueOf(yle.o6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 26));
        nva a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new s30(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.e = new u42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.d = h64Var;
        h64Var.b();
        this.d.setText(fj6.M0(2131747703, null));
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new xb6(1, false));
        ch9 ch9Var2 = this.b;
        n82 n82Var = new n82(this, context, (byte) 1);
        this.a = n82Var;
        ch9Var2.setAdapter(n82Var);
        this.b.setVerticalScrollbarPosition(fj6.a0 ? (byte) 1 : (byte) 2);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        frameLayout.addView(this.d, euh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        o0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lb2 lb2Var;
        bxb O0;
        bxb bxbVar = null;
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            long j = dxbVar.id;
            if (j == this.I) {
                this.h = dxbVar;
                m0();
                o0();
                return;
            }
            bxb bxbVar2 = this.n;
            if (bxbVar2 == null || bxbVar2.id != j) {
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
            if (i == ex7.A1) {
                if ((-this.I) == ((Long) objArr[0]).longValue()) {
                    lr5 lr5Var = this.parentLayout;
                    if (lr5Var == null || lr5Var.getLastFragment() != this) {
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
        int i3 = mk7.A5;
        if ((intValue & TLObject.FLAG_13) == 0 || this.f == null) {
            return;
        }
        bxb O02 = getMessagesController().O0(Long.valueOf(this.f.id));
        if (O02 != null) {
            this.f = O02;
        }
        if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((bxb) this.w.get(0)).id))) != null) {
            this.w.set(0, O0);
        }
        if (!this.s) {
            bxbVar = this.f;
        } else if (this.w.size() > 0) {
            bxbVar = (bxb) this.w.get(0);
        }
        if (bxbVar == null || (lb2Var = this.H) == null) {
            return;
        }
        if (!this.T) {
            lb2Var.setJoinRequest(bxbVar.join_request);
        }
        if (this.S) {
            return;
        }
        this.H.setJoinToSend(bxbVar.join_to_send);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 0);
        arrayList.add(new cne(this.b, 0, new Class[]{fr6.class}, new String[]{"statusColor"}, (Drawable[]) null, zb2Var, yle.s6));
        arrayList.add(new cne(this.b, 0, new Class[]{fr6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        return arrayList;
    }

    public final /* synthetic */ void h0(ze[] zeVarArr) {
        try {
            zeVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        zeVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        ex7 f = ex7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ex7.V, this.h, 0, bool, bool);
        nm.i3(new yb2(this, (byte) 1), 1000L);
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

    public final /* synthetic */ void j0(ze[] zeVarArr, bxb bxbVar, pj5 pj5Var) {
        byte b = 0;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            try {
                zeVar.dismiss();
            } catch (Throwable unused) {
            }
            zeVarArr[0] = null;
        }
        this.h.linked_chat_id = bxbVar.id;
        ex7 f = ex7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ex7.V, this.h, 0, bool, bool);
        nm.i3(new yb2(this, b), 1000L);
        if (pj5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            pj5Var.finishFragment();
        }
    }

    public final /* synthetic */ void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0(bxb bxbVar, pj5 pj5Var) {
        if (bxbVar == null) {
            return;
        }
        byte b = 3;
        if (!qe2.T(bxbVar)) {
            getMessagesController().R(getParentActivity(), bxbVar.id, this, new f92(this, pj5Var, b), null);
            return;
        }
        ze[] zeVarArr = {pj5Var == null ? new ze(3, null, getParentActivity()) : null};
        hud hudVar = new hud();
        hudVar.broadcast = mk7.k1(this.f);
        hudVar.group = mk7.k1(bxbVar);
        nm.i3(new wb2(this, zeVarArr, getConnectionsManager().sendRequest(hudVar, new rv0((Object) this, (Object) zeVarArr, (Object) bxbVar, (Object) pj5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void m0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            bxb O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            nva nvaVar = this.c;
            if (nvaVar != null) {
                nvaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new cnd((byte) 18), new fg(this, (byte) 13));
        }
    }

    public final void n0(bxb bxbVar, boolean z) {
        String a0;
        dxb P0 = getMessagesController().P0(bxbVar.id);
        byte b = 2;
        if (P0 == null) {
            if (z) {
                getMessagesController().h3(0, bxbVar.id, true);
                this.n = bxbVar;
                this.r = new ze(3, null, getParentActivity());
                nm.i3(new yb2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        ane.X(textView, yle.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((fj6.a0 ? 5 : 3) | 48);
        if (qe2.t0(bxbVar)) {
            boolean t0 = qe2.t0(this.f);
            String str = bxbVar.title;
            bxb bxbVar2 = this.f;
            a0 = !t0 ? fj6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, bxbVar2.title) : fj6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, bxbVar2.title);
        } else {
            a0 = fj6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, bxbVar.title, this.f.title);
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = h50.l(a0, "\n\n");
            l.append(fj6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(nm.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.s(nm.M(12.0f));
        cg0 cg0Var = new cg0(getParentActivity());
        cg0Var.setRoundRadius(nm.M(20.0f));
        frameLayout.addView(cg0Var, euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        sh4.w(textView2, yle.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((fj6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(bxbVar.title);
        boolean z2 = fj6.a0;
        frameLayout.addView(textView2, euh.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        sd0Var.o(bxbVar);
        cg0Var.g(bxbVar, sd0Var);
        alertDialog$Builder.j(fj6.M0(2131751303, null), new ag((Object) this, (Object) P0, (Object) bxbVar, (byte) 28));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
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
        bxb bxbVar;
        n82 n82Var;
        nva nvaVar;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z = this.s;
        bxb O0 = getMessagesController().O0(Long.valueOf(this.I));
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
                bxbVar = (bxb) this.w.get(0);
            }
            n82Var = this.a;
            if (n82Var != null) {
                n82Var.f();
            }
            nvaVar = this.c;
            if (nvaVar == null) {
                nvaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        bxbVar = this.f;
        if (bxbVar != null && ((!qe2.t0(bxbVar) || z) && (bxbVar.creator || ((tL_chatAdminRights = bxbVar.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.O = i5;
        }
        n82Var = this.a;
        if (n82Var != null) {
        }
        nvaVar = this.c;
        if (nvaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ex7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ex7.A1);
        m0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            p0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.b != null) {
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.h6, false);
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
                        ch9 ch9Var = this.b;
                        hiddenChildCount = i == 1 ? ch9Var.getHiddenChildCount() : i == 2 ? ch9Var.getCachedChildCount() : ch9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.b.getChildAt(i2);
                        } else {
                            ch9 ch9Var2 = this.b;
                            Z = i == 1 ? ch9Var2.Z(i2) : i == 2 ? ch9Var2.S(i2) : ch9Var2.R(i2);
                        }
                        if (Z instanceof fr6) {
                            fr6 fr6Var = (fr6) Z;
                            fr6Var.S = true;
                            fr6Var.L = v0;
                            fr6Var.M = v02;
                            if (i != 0) {
                                ((fr6) Z).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
