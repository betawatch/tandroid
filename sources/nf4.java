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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nf4 extends e {
    public boolean E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public po4 P;
    public bf4 Q;
    public final zw3 R;
    public srb a;
    public mf4 b;
    public final ee7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public hoa n;
    public int r;
    public long s;
    public long w;
    public rfc x;
    public rfc y;

    public nf4(ee7 ee7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        super(null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.r = -5;
        this.E = false;
        this.H = 0;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.R = new zw3(this, (byte) 23);
        this.c = ee7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Z(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131743458, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131743457, null);
            alertDialog$Builder.j(nd6.M0(2131754177, null), new fe(this) { // from class: af4
                public final /* synthetic */ nf4 b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar2, int i) {
                    byte b3 = b2;
                    nf4 nf4Var = this.b;
                    switch (b3) {
                        case 0:
                            nf4Var.h0();
                            break;
                        default:
                            nf4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(nd6.M0(2131747275, null), new fe(this) { // from class: af4
                public final /* synthetic */ nf4 b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar2, int i) {
                    byte b3 = b;
                    nf4 nf4Var = this.b;
                    switch (b3) {
                        case 0:
                            nf4Var.h0();
                            break;
                        default:
                            nf4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(ieVar);
        }
        return false;
    }

    public final void a0() {
        this.n.a(this.G && !this.e.isEmpty(), true);
    }

    public final void b0() {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || tL_exportedChatlistInvite.url == null || !this.G) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != tL_exportedChatlistInvite.peers.size();
        if (!z2) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(fh3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.G = false;
        a0();
    }

    public final void c0(po4 po4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        po4Var.a(nd6.M0(arrayList.size() >= Math.min(d0(), arrayList2.size()) ? 2131751390 : 2131745366, null), new ec7((Object) this, (Object) po4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof ue5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ue5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return Z(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        mf4 mf4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        i0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 16));
        this.n = this.simpleActionBar.u(nd6.M0(2131745642, null));
        a0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        srb srbVar = new srb(context, null, (byte) 7);
        this.a = srbVar;
        srbVar.setLayoutManager(new v66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        srb srbVar2 = this.a;
        mf4 mf4Var2 = new mf4(this);
        this.b = mf4Var2;
        srbVar2.setAdapter(mf4Var2);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        ye7 messagesController = getMessagesController();
        ee7 ee7Var = this.c;
        messagesController.z5(ee7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = fh3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = ee7Var.k;
            arrayList = ee7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !fh3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? rg4.j0(getMessagesController().N0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !fh3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
                arrayList2.add(Long.valueOf(dialog2.id));
            }
        }
        this.H = 1;
        if (tL_exportedChatlistInvite != null) {
            this.J = 1;
            this.I = 2;
            this.H = 4;
            this.K = 3;
        } else {
            this.J = -1;
            this.I = -1;
            this.K = -1;
            if (arrayList2.isEmpty()) {
                this.L = -1;
                this.M = -1;
                this.N = -1;
                this.O = -1;
                mf4Var = this.b;
                if (mf4Var != null) {
                    mf4Var.f();
                }
                return this.fragmentView;
            }
        }
        int i4 = this.H;
        int i5 = i4 + 1;
        this.L = i4;
        int i6 = i4 + 2;
        this.H = i6;
        this.M = i5;
        int size = (arrayList2.size() - 1) + i6;
        this.N = size;
        this.H = size + 1;
        this.O = size;
        mf4Var = this.b;
        if (mf4Var != null) {
        }
        return this.fragmentView;
    }

    public final int d0() {
        boolean p = getUserConfig().p();
        gs gsVar = getMessagesController().m4;
        return (p ? gsVar.k1 : gsVar.j1).f();
    }

    public final String e0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || (str = tL_exportedChatlistInvite.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void f0(int i, View view) {
        String str;
        nf4 nf4Var;
        if (getParentActivity() == null || !(view instanceof ue5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.M);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.G = true;
            a0();
            ((ue5) view).c(false, true);
            nf4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                hm.A3(i2, view, null);
                xx0.E.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().Y1(l));
                    TLRPC.User Y1 = getMessagesController().Y1(l);
                    str = (Y1 == null || !Y1.bot) ? nd6.M0(2131750671, null) : nd6.M0(2131750703, null);
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-longValue));
                    String M0 = de2.V(N0) ? de2.t0(N0) ? nd6.M0(2131750701, null) : nd6.M0(2131750674, null) : de2.t0(N0) ? nd6.M0(2131750690, null) : nd6.M0(2131750673, null);
                    arrayList2.add(N0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    d41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > d0()) {
                showDialog(new j66(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            nf4Var = this;
            arrayList.add(l);
            nf4Var.G = true;
            nf4Var.a0();
            ((ue5) view).c(true, true);
        }
        nf4Var.b0();
        nf4Var.k0(true);
        nf4Var.l0();
    }

    public final void g0(TLRPC.TL_error tL_error) {
        nf4 nf4Var;
        j0(false);
        this.E = false;
        if (tL_error == null) {
            nf4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new j66(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            nf4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                nf4Var.showDialog(new j66(4, nf4Var.currentAccount, null, nf4Var.getParentActivity(), nf4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                nf4Var.showDialog(new j66(13, nf4Var.currentAccount, null, nf4Var.getParentActivity(), nf4Var));
                return;
            }
        }
        nf4Var.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || this.E || !this.G) {
            return;
        }
        byte b = 1;
        j0(true);
        this.E = true;
        tL_exportedChatlistInvite.peers.clear();
        int i = 0;
        while (true) {
            arrayList = this.e;
            if (i >= arrayList.size()) {
                break;
            }
            tL_exportedChatlistInvite.peers.add(getMessagesController().z1(((Long) arrayList.get(i)).longValue()));
            i++;
        }
        TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = this.c.a;
        tL_chatlists_editExportedInvite.slug = e0();
        tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
        tL_chatlists_editExportedInvite.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tL_chatlists_editExportedInvite.peers.add(getMessagesController().k1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new ye4(this, b));
        rfc rfcVar = this.y;
        if (rfcVar != null) {
            rfcVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void i0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? nd6.M0(2131750637, null) : tL_exportedChatlistInvite.title;
        eoa eoaVar = this.simpleActionBar;
        if (!z) {
            eoaVar.setTitle(M0);
        } else {
            eoaVar.getClass();
            eoaVar.L(M0, false, 220L, r53.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            hm.r(this.R);
        }
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            hoaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        po4 po4Var = this.P;
        if (po4Var != null) {
            ArrayList arrayList = this.e;
            po4Var.b(arrayList.size() <= 0 ? nd6.N0("FilterInviteHeaderChatsEmpty") : nd6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(d0(), arrayList2.size());
                this.P.a(nd6.M0(!z2 ? 2131745366 : 2131751390, null), new zdc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                hm.g2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        bf4 bf4Var = this.Q;
        if (bf4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = nd6.M0(2131750683, null);
            osa osaVar = bf4Var.a;
            osaVar.setText(M0);
            osaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = bf4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ee7 ee7Var = this.c;
        Spannable A5 = s67.A5(uw3.m(ee7Var.b, fontMetricsInt, false, null, 0), ee7Var.c, fontMetricsInt, false);
        bf4 bf4Var2 = this.Q;
        SpannableStringBuilder R2 = hm.R2(nd6.F("FilterInviteHeader", this.e.size(), A5));
        boolean z = ee7Var.n;
        osa osaVar2 = bf4Var2.a;
        osaVar2.setText(R2);
        osaVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return Z(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.F != 0) {
            getConnectionsManager().cancelRequest(this.F, true);
            this.F = 0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
