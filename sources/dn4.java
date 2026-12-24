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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dn4 extends e {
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
    public kw4 S;
    public rm4 T;
    public final j24 U;
    public b9c a;
    public cn4 b;
    public final vp7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public y4b n;
    public int r;
    public long s;
    public long w;
    public kyc x;
    public kyc y;

    public dn4(vp7 vp7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new j24((Object) this, (byte) 27);
        this.c = vp7Var;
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
        cn4 cn4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        p0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 16));
        this.n = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        h0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        b9c b9cVar = new b9c(context, null, (byte) 7);
        this.a = b9cVar;
        b9cVar.setLayoutManager(new di6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        b9c b9cVar2 = this.a;
        cn4 cn4Var2 = new cn4(this);
        this.b = cn4Var2;
        b9cVar2.setAdapter(cn4Var2);
        this.a.setOnItemClickListener(new t(this, (byte) 27));
        pq7 messagesController = getMessagesController();
        vp7 vp7Var = this.c;
        messagesController.D5(vp7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = km3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = vp7Var.k;
            arrayList = vp7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !km3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? go4.q0(getMessagesController().N0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !km3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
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
                cn4Var = this.b;
                if (cn4Var != null) {
                    cn4Var.f();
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
        cn4Var = this.b;
        if (cn4Var != null) {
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
            String M0 = xo6.M0(2131743281, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131743280, null);
            alertDialog$Builder.j(xo6.M0(2131754169, null), new we(this) { // from class: qm4
                public final /* synthetic */ dn4 b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i) {
                    byte b3 = b2;
                    dn4 dn4Var = this.b;
                    switch (b3) {
                        case 0:
                            dn4Var.o0();
                            break;
                        default:
                            dn4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(xo6.M0(2131747142, null), new we(this) { // from class: qm4
                public final /* synthetic */ dn4 b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i) {
                    byte b3 = b;
                    dn4 dn4Var = this.b;
                    switch (b3) {
                        case 0:
                            dn4Var.o0();
                            break;
                        default:
                            dn4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(efVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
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
                if (!arrayList.contains(Long.valueOf(km3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void j0(kw4 kw4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(k0(), arrayList2.size())));
        }
        kw4Var.a(xo6.M0(arrayList.size() >= Math.min(k0(), arrayList2.size()) ? 2131751380 : 2131745223, null), new xn7((Object) this, (Object) kw4Var, z, (byte) 20));
        this.J = true;
        i0();
        h0();
        r0(true);
        s0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof mp5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((mp5) childAt).c(arrayList.contains((Long) tag), true);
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
        dn4 dn4Var;
        if (getParentActivity() == null || !(view instanceof mp5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.P);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.J = true;
            h0();
            ((mp5) view).c(false, true);
            dn4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                cn.E3(i2, view, null);
                tz0.H.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().a2(l));
                    TLRPC.User a2 = getMessagesController().a2(l);
                    str = (a2 == null || !a2.bot) ? xo6.M0(2131750661, null) : xo6.M0(2131750693, null);
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-longValue));
                    String M0 = hh2.V(N0) ? hh2.t0(N0) ? xo6.M0(2131750691, null) : xo6.M0(2131750664, null) : hh2.t0(N0) ? xo6.M0(2131750680, null) : xo6.M0(2131750663, null);
                    arrayList2.add(N0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    d61.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > k0()) {
                showDialog(new rh6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            dn4Var = this;
            arrayList.add(l);
            dn4Var.J = true;
            dn4Var.h0();
            ((mp5) view).c(true, true);
        }
        dn4Var.i0();
        dn4Var.r0(true);
        dn4Var.s0();
    }

    public final void n0(TLRPC.TL_error tL_error) {
        dn4 dn4Var;
        q0(false);
        this.H = false;
        if (tL_error == null) {
            dn4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new rh6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            dn4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                dn4Var.showDialog(new rh6(4, dn4Var.currentAccount, null, dn4Var.getParentActivity(), dn4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                dn4Var.showDialog(new rh6(13, dn4Var.currentAccount, null, dn4Var.getParentActivity(), dn4Var));
                return;
            }
        }
        dn4Var.finishFragment();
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
            tL_exportedChatlistInvite.peers.add(getMessagesController().B1(((Long) arrayList.get(i)).longValue()));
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
            tLMethod_chatlists_editExportedInvite.peers.add(getMessagesController().m1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tLMethod_chatlists_editExportedInvite, new om4(this, b));
        kyc kycVar = this.y;
        if (kycVar != null) {
            kycVar.a(tL_exportedChatlistInvite);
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
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? xo6.M0(2131750627, null) : tL_exportedChatlistInvite.title;
        v4b v4bVar = this.simpleActionBar;
        if (!z) {
            v4bVar.setTitle(M0);
            return;
        }
        v4bVar.getClass();
        m93 m93Var = m93.h;
        if (v4bVar.N()) {
            v4bVar.c.f(M0, false, 220L, m93Var);
        } else {
            v4bVar.setTitle(M0);
        }
    }

    public final void q0(boolean z) {
        if (!z) {
            cn.r(this.U);
        }
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            y4bVar.b(z);
        }
    }

    public final void r0(boolean z) {
        kw4 kw4Var = this.S;
        if (kw4Var != null) {
            ArrayList arrayList = this.e;
            kw4Var.b(arrayList.size() <= 0 ? xo6.N0("FilterInviteHeaderChatsEmpty") : xo6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(k0(), arrayList2.size());
                this.S.a(xo6.M0(!z2 ? 2131745223 : 2131751380, null), new gwc((byte) 19, this, z2));
            } else {
                this.S.a("", null);
            }
            if (z) {
                cn.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void s0() {
        rm4 rm4Var = this.T;
        if (rm4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = xo6.M0(2131750673, null);
            e9b e9bVar = rm4Var.a;
            e9bVar.setText(M0);
            e9bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = rm4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        vp7 vp7Var = this.c;
        Spannable O5 = fi7.O5(u24.m(vp7Var.b, fontMetricsInt, false, null, 0), vp7Var.c, fontMetricsInt, false);
        rm4 rm4Var2 = this.T;
        SpannableStringBuilder V2 = cn.V2(xo6.F("FilterInviteHeader", this.e.size(), O5));
        boolean z = vp7Var.n;
        e9b e9bVar2 = rm4Var2.a;
        e9bVar2.setText(V2);
        e9bVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
