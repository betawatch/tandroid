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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dc2 extends e implements uv7 {
    public kb2 H;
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
    public m82 a;
    public kf9 b;
    public tta c;
    public g64 d;
    public t42 e;
    public tub f;
    public vub h;
    public tub n;
    public ze r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.p6));
        hashSet.add(Integer.valueOf(aje.o6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 26));
        tta a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new s30(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.e = new t42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.d = g64Var;
        g64Var.b();
        this.d.setText(ki6.M0(2131747736, null));
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new tb6(1, false));
        kf9 kf9Var2 = this.b;
        m82 m82Var = new m82(this, context, (byte) 1);
        this.a = m82Var;
        kf9Var2.setAdapter(m82Var);
        this.b.setVerticalScrollbarPosition(ki6.a0 ? (byte) 1 : (byte) 2);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        frameLayout.addView(this.d, nqh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        o0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kb2 kb2Var;
        tub O0;
        tub tubVar = null;
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            long j = vubVar.id;
            if (j == this.I) {
                this.h = vubVar;
                m0();
                o0();
                return;
            }
            tub tubVar2 = this.n;
            if (tubVar2 == null || tubVar2.id != j) {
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
            if (i == yv7.A1) {
                if ((-this.I) == ((Long) objArr[0]).longValue()) {
                    jr5 jr5Var = this.parentLayout;
                    if (jr5Var == null || jr5Var.getLastFragment() != this) {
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
        int i3 = gj7.A5;
        if ((intValue & TLObject.FLAG_13) == 0 || this.f == null) {
            return;
        }
        tub O02 = getMessagesController().O0(Long.valueOf(this.f.id));
        if (O02 != null) {
            this.f = O02;
        }
        if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((tub) this.w.get(0)).id))) != null) {
            this.w.set(0, O0);
        }
        if (!this.s) {
            tubVar = this.f;
        } else if (this.w.size() > 0) {
            tubVar = (tub) this.w.get(0);
        }
        if (tubVar == null || (kb2Var = this.H) == null) {
            return;
        }
        if (!this.T) {
            kb2Var.setJoinRequest(tubVar.join_request);
        }
        if (this.S) {
            return;
        }
        this.H.setJoinToSend(tubVar.join_to_send);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 0);
        arrayList.add(new eke(this.b, 0, new Class[]{kq6.class}, new String[]{"statusColor"}, (Drawable[]) null, yb2Var, aje.s6));
        arrayList.add(new eke(this.b, 0, new Class[]{kq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        return arrayList;
    }

    public final /* synthetic */ void h0(ze[] zeVarArr) {
        try {
            zeVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        zeVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        yv7 f = yv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(yv7.V, this.h, 0, bool, bool);
        nm.i3(new xb2(this, (byte) 1), 1000L);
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

    public final /* synthetic */ void j0(ze[] zeVarArr, tub tubVar, nj5 nj5Var) {
        byte b = 0;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            try {
                zeVar.dismiss();
            } catch (Throwable unused) {
            }
            zeVarArr[0] = null;
        }
        this.h.linked_chat_id = tubVar.id;
        yv7 f = yv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(yv7.V, this.h, 0, bool, bool);
        nm.i3(new xb2(this, b), 1000L);
        if (nj5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            nj5Var.finishFragment();
        }
    }

    public final /* synthetic */ void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0(tub tubVar, nj5 nj5Var) {
        if (tubVar == null) {
            return;
        }
        byte b = 3;
        if (!pe2.T(tubVar)) {
            getMessagesController().R(getParentActivity(), tubVar.id, this, new e92(this, nj5Var, b), null);
            return;
        }
        ze[] zeVarArr = {nj5Var == null ? new ze(3, null, getParentActivity()) : null};
        mrd mrdVar = new mrd();
        mrdVar.broadcast = gj7.k1(this.f);
        mrdVar.group = gj7.k1(tubVar);
        nm.i3(new vb2(this, zeVarArr, getConnectionsManager().sendRequest(mrdVar, new rv0((Object) this, (Object) zeVarArr, (Object) tubVar, (Object) nj5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void m0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            tub O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            tta ttaVar = this.c;
            if (ttaVar != null) {
                ttaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new hkd((byte) 18), new fg(this, (byte) 13));
        }
    }

    public final void n0(tub tubVar, boolean z) {
        String a0;
        vub P0 = getMessagesController().P0(tubVar.id);
        byte b = 2;
        if (P0 == null) {
            if (z) {
                getMessagesController().j3(0, tubVar.id, true);
                this.n = tubVar;
                this.r = new ze(3, null, getParentActivity());
                nm.i3(new xb2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        cke.X(textView, aje.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((ki6.a0 ? 5 : 3) | 48);
        if (pe2.t0(tubVar)) {
            boolean t0 = pe2.t0(this.f);
            String str = tubVar.title;
            tub tubVar2 = this.f;
            a0 = !t0 ? ki6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, tubVar2.title) : ki6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, tubVar2.title);
        } else {
            a0 = ki6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, tubVar.title, this.f.title);
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = h50.l(a0, "\n\n");
            l.append(ki6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(nm.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.s(nm.M(12.0f));
        cg0 cg0Var = new cg0(getParentActivity());
        cg0Var.setRoundRadius(nm.M(20.0f));
        frameLayout.addView(cg0Var, nqh.d(40, 40.0f, (ki6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        rh4.w(textView2, aje.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((ki6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(tubVar.title);
        boolean z2 = ki6.a0;
        frameLayout.addView(textView2, nqh.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        sd0Var.o(tubVar);
        cg0Var.g(tubVar, sd0Var);
        alertDialog$Builder.j(ki6.M0(2131751303, null), new ag((Object) this, (Object) P0, (Object) tubVar, (byte) 28));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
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
        tub tubVar;
        m82 m82Var;
        tta ttaVar;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z = this.s;
        tub O0 = getMessagesController().O0(Long.valueOf(this.I));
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
                tubVar = (tub) this.w.get(0);
            }
            m82Var = this.a;
            if (m82Var != null) {
                m82Var.f();
            }
            ttaVar = this.c;
            if (ttaVar == null) {
                ttaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        tubVar = this.f;
        if (tubVar != null && ((!pe2.t0(tubVar) || z) && (tubVar.creator || ((tL_chatAdminRights = tubVar.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.O = i5;
        }
        m82Var = this.a;
        if (m82Var != null) {
        }
        ttaVar = this.c;
        if (ttaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, yv7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yv7.A1);
        m0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            p0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.b != null) {
                int v0 = aje.v0(null, aje.s6, false);
                int v02 = aje.v0(null, aje.h6, false);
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
                        kf9 kf9Var = this.b;
                        hiddenChildCount = i == 1 ? kf9Var.getHiddenChildCount() : i == 2 ? kf9Var.getCachedChildCount() : kf9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.b.getChildAt(i2);
                        } else {
                            kf9 kf9Var2 = this.b;
                            Z = i == 1 ? kf9Var2.Z(i2) : i == 2 ? kf9Var2.S(i2) : kf9Var2.R(i2);
                        }
                        if (Z instanceof kq6) {
                            kq6 kq6Var = (kq6) Z;
                            kq6Var.S = true;
                            kq6Var.L = v0;
                            kq6Var.M = v02;
                            if (i != 0) {
                                ((kq6) Z).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
