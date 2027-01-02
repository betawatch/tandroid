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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ba2 extends e implements fq7 {
    public k92 H;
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
    public st a;
    public a89 b;
    public zja c;
    public q24 d;
    public d32 e;
    public jlb f;
    public nlb h;
    public jlb n;
    public bf r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.p6));
        hashSet.add(Integer.valueOf(eve.o6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.a9));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        zja a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new m30(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        this.e = new d32(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        q24 q24Var = new q24(context, null);
        this.d = q24Var;
        q24Var.b();
        this.d.setText(md6.M0(2131747703, null));
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new h66(1, false));
        a89 a89Var2 = this.b;
        st stVar = new st((byte) 2, context, (Object) this);
        this.a = stVar;
        a89Var2.setAdapter(stVar);
        this.b.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        frameLayout.addView(this.d, f2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        m0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k92 k92Var;
        jlb O0;
        jlb jlbVar = null;
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            long j = nlbVar.id;
            if (j == this.I) {
                this.h = nlbVar;
                k0();
                m0();
                return;
            }
            jlb jlbVar2 = this.n;
            if (jlbVar2 == null || jlbVar2.id != j) {
                return;
            }
            try {
                this.r.dismiss();
            } catch (Throwable unused) {
            }
            this.r = null;
            l0(false, this.n);
            this.n = null;
            return;
        }
        if (i != 2) {
            if (i == jq7.A1) {
                if ((-this.I) == ((Long) objArr[0]).longValue()) {
                    hm5 hm5Var = this.parentLayout;
                    if (hm5Var == null || hm5Var.getLastFragment() != this) {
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
        int i3 = rd7.A5;
        if ((intValue & TLObject.FLAG_13) == 0 || this.f == null) {
            return;
        }
        jlb O02 = getMessagesController().O0(Long.valueOf(this.f.id));
        if (O02 != null) {
            this.f = O02;
        }
        if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((jlb) this.w.get(0)).id))) != null) {
            this.w.set(0, O0);
        }
        if (!this.s) {
            jlbVar = this.f;
        } else if (this.w.size() > 0) {
            jlbVar = (jlb) this.w.get(0);
        }
        if (jlbVar == null || (k92Var = this.H) == null) {
            return;
        }
        if (!this.T) {
            k92Var.setJoinRequest(jlbVar.join_request);
        }
        if (this.S) {
            return;
        }
        this.H.setJoinToSend(jlbVar.join_to_send);
    }

    public final /* synthetic */ void e0(bf[] bfVarArr) {
        try {
            bfVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        bfVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        jq7 f = jq7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(jq7.V, this.h, 0, bool, bool);
        pm.i3(new v92(this, (byte) 1), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    public final /* synthetic */ void g0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        w92 w92Var = new w92(this, (byte) 0);
        arrayList.add(new hwe(this.b, 0, new Class[]{il6.class}, new String[]{"statusColor"}, (Drawable[]) null, w92Var, eve.s6));
        arrayList.add(new hwe(this.b, 0, new Class[]{il6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, w92Var, eve.h6));
        return arrayList;
    }

    public final /* synthetic */ void h0(bf[] bfVarArr, jlb jlbVar, ue5 ue5Var) {
        byte b = 0;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            try {
                bfVar.dismiss();
            } catch (Throwable unused) {
            }
            bfVarArr[0] = null;
        }
        this.h.linked_chat_id = jlbVar.id;
        jq7 f = jq7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(jq7.V, this.h, 0, bool, bool);
        pm.i3(new v92(this, b), 1000L);
        if (ue5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            ue5Var.finishFragment();
        }
    }

    public final /* synthetic */ void i0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(jlb jlbVar, ue5 ue5Var) {
        if (jlbVar == null) {
            return;
        }
        byte b = 3;
        if (!lc2.T(jlbVar)) {
            getMessagesController().R(getParentActivity(), jlbVar.id, this, new i72(this, ue5Var, b), null);
            return;
        }
        bf[] bfVarArr = {ue5Var == null ? new bf(3, null, getParentActivity()) : null};
        o3e o3eVar = new o3e();
        o3eVar.broadcast = rd7.k1(this.f);
        o3eVar.group = rd7.k1(jlbVar);
        pm.i3(new t92(this, bfVarArr, getConnectionsManager().sendRequest(o3eVar, new cv0((Object) this, (Object) bfVarArr, (Object) jlbVar, (Object) ue5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void k0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            jlb O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            zja zjaVar = this.c;
            if (zjaVar != null) {
                zjaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new jwd((byte) 18), new jg(this, (byte) 13));
        }
    }

    public final void l0(boolean z, jlb jlbVar) {
        String a0;
        nlb P0 = getMessagesController().P0(jlbVar.id);
        byte b = 2;
        if (P0 == null) {
            if (z) {
                getMessagesController().h3(0, jlbVar.id, true);
                this.n = jlbVar;
                this.r = new bf(3, null, getParentActivity());
                pm.i3(new v92(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        fwe.X(textView, eve.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((md6.a0 ? 5 : 3) | 48);
        if (lc2.t0(jlbVar)) {
            boolean t0 = lc2.t0(this.f);
            String str = jlbVar.title;
            jlb jlbVar2 = this.f;
            a0 = !t0 ? md6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, jlbVar2.title) : md6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, jlbVar2.title);
        } else {
            a0 = md6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, jlbVar.title, this.f.title);
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = b50.l(a0, "\n\n");
            l.append(md6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(pm.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        md0 md0Var = new md0((ave) null);
        md0Var.s(pm.M(12.0f));
        vf0 vf0Var = new vf0(getParentActivity());
        vf0Var.setRoundRadius(pm.M(20.0f));
        frameLayout.addView(vf0Var, f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        vd4.x(textView2, eve.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((md6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(jlbVar.title);
        boolean z2 = md6.a0;
        frameLayout.addView(textView2, f2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        md0Var.o(jlbVar);
        vf0Var.h(jlbVar, md0Var);
        alertDialog$Builder.j(md6.M0(2131751303, null), new eg((Object) this, (Object) P0, (Object) jlbVar, (byte) 28));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        showDialog(alertDialog$Builder.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0() {
        int i;
        jlb jlbVar;
        st stVar;
        zja zjaVar;
        klb klbVar;
        boolean z = this.s;
        jlb O0 = getMessagesController().O0(Long.valueOf(this.I));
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
                jlbVar = (jlb) this.w.get(0);
            }
            stVar = this.a;
            if (stVar != null) {
                stVar.f();
            }
            zjaVar = this.c;
            if (zjaVar == null) {
                zjaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        jlbVar = this.f;
        if (jlbVar != null && ((!lc2.t0(jlbVar) || z) && (jlbVar.creator || ((klbVar = jlbVar.admin_rights) != null && klbVar.ban_users)))) {
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.O = i5;
        }
        stVar = this.a;
        if (stVar != null) {
        }
        zjaVar = this.c;
        if (zjaVar == null) {
        }
    }

    public final void n0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.b != null) {
                int v0 = eve.v0(null, eve.s6, false);
                int v02 = eve.v0(null, eve.h6, false);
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
                        a89 a89Var = this.b;
                        hiddenChildCount = i == 1 ? a89Var.getHiddenChildCount() : i == 2 ? a89Var.getCachedChildCount() : a89Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.b.getChildAt(i2);
                        } else {
                            a89 a89Var2 = this.b;
                            Z = i == 1 ? a89Var2.Z(i2) : i == 2 ? a89Var2.S(i2) : a89Var2.R(i2);
                        }
                        if (Z instanceof il6) {
                            il6 il6Var = (il6) Z;
                            il6Var.S = true;
                            il6Var.L = v0;
                            il6Var.M = v02;
                            if (i != 0) {
                                ((il6) Z).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, jq7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, jq7.A1);
        k0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, jq7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
