// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_editExportedInvite;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bn4 extends e {
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public iw4 S;
    public pm4 T;
    public final b24 U;
    public t7c a;
    public an4 b;
    public final ip7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public y3b n;
    public int r;
    public long s;
    public long w;
    public cxc x;
    public cxc y;

    public bn4(ip7 ip7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        super(null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.r = -5;
        this.H = false;
        this.K = 0;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.U = new b24((Object) this, (byte) 28);
        this.c = ip7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return g0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        an4 an4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        p0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 16));
        this.n = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        h0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t7c t7cVar = new t7c(context, null, (byte) 7);
        this.a = t7cVar;
        t7cVar.setLayoutManager(new bi6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        t7c t7cVar2 = this.a;
        an4 an4Var2 = new an4(this);
        this.b = an4Var2;
        t7cVar2.setAdapter(an4Var2);
        this.a.setOnItemClickListener(new t(this, (byte) 27));
        cq7 messagesController = getMessagesController();
        ip7 ip7Var = this.c;
        messagesController.E5(ip7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = im3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = ip7Var.k;
            arrayList = ip7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !im3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? eo4.q0(getMessagesController().O0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !im3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
                arrayList2.add(Long.valueOf(dialog2.id));
            }
        }
        this.K = 1;
        if (tL_exportedChatlistInvite != null) {
            this.M = 1;
            this.L = 2;
            this.K = 4;
            this.N = 3;
        } else {
            this.M = -1;
            this.L = -1;
            this.N = -1;
            if (arrayList2.isEmpty()) {
                this.O = -1;
                this.P = -1;
                this.Q = -1;
                this.R = -1;
                an4Var = this.b;
                if (an4Var != null) {
                    an4Var.f();
                }
                return this.fragmentView;
            }
        }
        int i4 = this.K;
        int i5 = i4 + 1;
        this.O = i4;
        int i6 = i4 + 2;
        this.K = i6;
        this.P = i5;
        int size = (arrayList2.size() - 1) + i6;
        this.Q = size;
        this.K = size + 1;
        this.R = size;
        an4Var = this.b;
        if (an4Var != null) {
        }
        return this.fragmentView;
    }

    public final boolean g0(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131743284, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131743283, null);
            alertDialog$Builder.j(uo6.M0(2131754169, null), new we(this) { // from class: om4
                public final /* synthetic */ bn4 b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i) {
                    byte b3 = b2;
                    bn4 bn4Var = this.b;
                    switch (b3) {
                        case 0:
                            bn4Var.o0();
                            break;
                        default:
                            bn4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(uo6.M0(2131747145, null), new we(this) { // from class: om4
                public final /* synthetic */ bn4 b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i) {
                    byte b3 = b;
                    bn4 bn4Var = this.b;
                    switch (b3) {
                        case 0:
                            bn4Var.o0();
                            break;
                        default:
                            bn4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(efVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        this.n.a(this.J && !this.e.isEmpty(), true);
    }

    public final void i0() {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || tL_exportedChatlistInvite.url == null || !this.J) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != tL_exportedChatlistInvite.peers.size();
        if (!z2) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(im3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.J = false;
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(iw4 iw4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(k0(), arrayList2.size())));
        }
        iw4Var.a(uo6.M0(arrayList.size() >= Math.min(k0(), arrayList2.size()) ? 2131751380 : 2131745226, null), new jn7((Object) this, (Object) iw4Var, z, (byte) 20));
        this.J = true;
        i0();
        h0();
        r0(true);
        s0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof ip5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ip5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int k0() {
        boolean p = getUserConfig().p();
        ht htVar = getMessagesController().r4;
        return (p ? htVar.r1 : htVar.q1).f();
    }

    public final String l0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || (str = tL_exportedChatlistInvite.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void m0(int i, View view) {
        String str;
        bn4 bn4Var;
        if (getParentActivity() == null || !(view instanceof ip5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.P);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.J = true;
            h0();
            ((ip5) view).c(false, true);
            bn4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                cn.E3(i2, view, null);
                sz0.H.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    TLRPC.User b2 = getMessagesController().b2(l);
                    str = (b2 == null || !b2.bot) ? uo6.M0(2131750661, null) : uo6.M0(2131750693, null);
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    String M0 = fh2.V(O0) ? fh2.t0(O0) ? uo6.M0(2131750691, null) : uo6.M0(2131750664, null) : fh2.t0(O0) ? uo6.M0(2131750680, null) : uo6.M0(2131750663, null);
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    b61.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > k0()) {
                showDialog(new ph6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            bn4Var = this;
            arrayList.add(l);
            bn4Var.J = true;
            bn4Var.h0();
            ((ip5) view).c(true, true);
        }
        bn4Var.i0();
        bn4Var.r0(true);
        bn4Var.s0();
    }

    public final void n0(TLRPC.TL_error tL_error) {
        bn4 bn4Var;
        q0(false);
        this.H = false;
        if (tL_error == null) {
            bn4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new ph6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            bn4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                bn4Var.showDialog(new ph6(4, bn4Var.currentAccount, null, bn4Var.getParentActivity(), bn4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                bn4Var.showDialog(new ph6(13, bn4Var.currentAccount, null, bn4Var.getParentActivity(), bn4Var));
                return;
            }
        }
        bn4Var.finishFragment();
    }

    public final void o0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || this.H || !this.J) {
            return;
        }
        byte b = 1;
        q0(true);
        this.H = true;
        tL_exportedChatlistInvite.peers.clear();
        int i = 0;
        while (true) {
            arrayList = this.e;
            if (i >= arrayList.size()) {
                break;
            }
            tL_exportedChatlistInvite.peers.add(getMessagesController().C1(((Long) arrayList.get(i)).longValue()));
            i++;
        }
        TLMethod_chatlists_editExportedInvite tLMethod_chatlists_editExportedInvite = new TLMethod_chatlists_editExportedInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tLMethod_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = this.c.a;
        tLMethod_chatlists_editExportedInvite.slug = l0();
        tLMethod_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
        tLMethod_chatlists_editExportedInvite.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tLMethod_chatlists_editExportedInvite.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tLMethod_chatlists_editExportedInvite, new mm4(this, b));
        cxc cxcVar = this.y;
        if (cxcVar != null) {
            cxcVar.a(tL_exportedChatlistInvite);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return g0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? uo6.M0(2131750627, null) : tL_exportedChatlistInvite.title;
        v3b v3bVar = this.simpleActionBar;
        if (!z) {
            v3bVar.setTitle(M0);
            return;
        }
        v3bVar.getClass();
        k93 k93Var = k93.h;
        if (v3bVar.O()) {
            v3bVar.c.f(M0, false, 220L, k93Var);
        } else {
            v3bVar.setTitle(M0);
        }
    }

    public final void q0(boolean z) {
        if (!z) {
            cn.r(this.U);
        }
        y3b y3bVar = this.n;
        if (y3bVar != null) {
            y3bVar.b(z);
        }
    }

    public final void r0(boolean z) {
        iw4 iw4Var = this.S;
        if (iw4Var != null) {
            ArrayList arrayList = this.e;
            iw4Var.b(arrayList.size() <= 0 ? uo6.N0("FilterInviteHeaderChatsEmpty") : uo6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(k0(), arrayList2.size());
                this.S.a(uo6.M0(!z2 ? 2131745226 : 2131751380, null), new xuc((byte) 19, this, z2));
            } else {
                this.S.a("", null);
            }
            if (z) {
                cn.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void s0() {
        pm4 pm4Var = this.T;
        if (pm4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = uo6.M0(2131750673, null);
            f8b f8bVar = pm4Var.a;
            f8bVar.setText(M0);
            f8bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = pm4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ip7 ip7Var = this.c;
        Spannable O5 = qh7.O5(s24.m(ip7Var.b, fontMetricsInt, false, null, 0), ip7Var.c, fontMetricsInt, false);
        pm4 pm4Var2 = this.T;
        SpannableStringBuilder V2 = cn.V2(uo6.F("FilterInviteHeader", this.e.size(), O5));
        boolean z = ip7Var.n;
        f8b f8bVar2 = pm4Var2.a;
        f8bVar2.setText(V2);
        f8bVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
