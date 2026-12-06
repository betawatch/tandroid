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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rh4 extends e {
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
    public qq4 P;
    public fh4 Q;
    public final dy3 R;
    public iwb a;
    public qh4 b;
    public final wg7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public dta n;
    public int r;
    public long s;
    public long w;
    public mkc x;
    public mkc y;

    public rh4(wg7 wg7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new dy3(this, (byte) 23);
        this.c = wg7Var;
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
            String M0 = fg6.M0(2131743432, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131743431, null);
            alertDialog$Builder.j(fg6.M0(2131754201, null), new td(this) { // from class: eh4
                public final /* synthetic */ rh4 b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i) {
                    byte b3 = b2;
                    rh4 rh4Var = this.b;
                    switch (b3) {
                        case 0:
                            rh4Var.h0();
                            break;
                        default:
                            rh4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fg6.M0(2131747255, null), new td(this) { // from class: eh4
                public final /* synthetic */ rh4 b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i) {
                    byte b3 = b;
                    rh4 rh4Var = this.b;
                    switch (b3) {
                        case 0:
                            rh4Var.h0();
                            break;
                        default:
                            rh4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(wdVar);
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
                if (!arrayList.contains(Long.valueOf(ai3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(qq4 qq4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        qq4Var.a(fg6.M0(arrayList.size() >= Math.min(d0(), arrayList2.size()) ? 2131751415 : 2131745343, null), new we7((Object) this, (Object) qq4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof jh5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((jh5) childAt).c(arrayList.contains((Long) tag), true);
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
        qh4 qh4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        i0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 15));
        this.n = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        a0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        iwb iwbVar = new iwb(context, null, (byte) 7);
        this.a = iwbVar;
        iwbVar.setLayoutManager(new l96(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        iwb iwbVar2 = this.a;
        qh4 qh4Var2 = new qh4(this);
        this.b = qh4Var2;
        iwbVar2.setAdapter(qh4Var2);
        this.a.setOnItemClickListener(new u(this, (byte) 26));
        qh7 messagesController = getMessagesController();
        wg7 wg7Var = this.c;
        messagesController.z5(wg7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = ai3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = wg7Var.k;
            arrayList = wg7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !ai3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? vi4.j0(getMessagesController().M0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !ai3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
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
                qh4Var = this.b;
                if (qh4Var != null) {
                    qh4Var.f();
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
        qh4Var = this.b;
        if (qh4Var != null) {
        }
        return this.fragmentView;
    }

    public final int d0() {
        boolean p = getUserConfig().p();
        yr yrVar = getMessagesController().n4;
        return (p ? yrVar.n1 : yrVar.m1).f();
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
        rh4 rh4Var;
        if (getParentActivity() == null || !(view instanceof jh5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.M);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.G = true;
            a0();
            ((jh5) view).c(false, true);
            rh4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                ul.C3(i2, view, null);
                by0.E.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    str = (X1 == null || !X1.bot) ? fg6.M0(2131750696, null) : fg6.M0(2131750728, null);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                    String M02 = se2.V(M0) ? se2.t0(M0) ? fg6.M0(2131750726, null) : fg6.M0(2131750699, null) : se2.t0(M0) ? fg6.M0(2131750715, null) : fg6.M0(2131750698, null);
                    arrayList2.add(M0);
                    str = M02;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    h41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > d0()) {
                showDialog(new z86(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            rh4Var = this;
            arrayList.add(l);
            rh4Var.G = true;
            rh4Var.a0();
            ((jh5) view).c(true, true);
        }
        rh4Var.b0();
        rh4Var.k0(true);
        rh4Var.l0();
    }

    public final void g0(TLRPC.TL_error tL_error) {
        rh4 rh4Var;
        j0(false);
        this.E = false;
        if (tL_error == null) {
            rh4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new z86(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            rh4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                rh4Var.showDialog(new z86(4, rh4Var.currentAccount, null, rh4Var.getParentActivity(), rh4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                rh4Var.showDialog(new z86(13, rh4Var.currentAccount, null, rh4Var.getParentActivity(), rh4Var));
                return;
            }
        }
        rh4Var.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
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
            tL_exportedChatlistInvite.peers.add(getMessagesController().y1(((Long) arrayList.get(i)).longValue()));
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
            tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new ch4(this, b));
        mkc mkcVar = this.y;
        if (mkcVar != null) {
            mkcVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void i0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? fg6.M0(2131750662, null) : tL_exportedChatlistInvite.title;
        ata ataVar = this.simpleActionBar;
        if (!z) {
            ataVar.setTitle(M0);
            return;
        }
        ataVar.getClass();
        n63 n63Var = n63.h;
        if (ataVar.N()) {
            ataVar.c.e(M0, false, 220L, n63Var);
        } else {
            ataVar.setTitle(M0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            ul.r(this.R);
        }
        dta dtaVar = this.n;
        if (dtaVar != null) {
            dtaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        qq4 qq4Var = this.P;
        if (qq4Var != null) {
            ArrayList arrayList = this.e;
            qq4Var.b(arrayList.size() <= 0 ? fg6.N0("FilterInviteHeaderChatsEmpty") : fg6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(d0(), arrayList2.size());
                this.P.a(fg6.M0(!z2 ? 2131745343 : 2131751415, null), new tic((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                ul.i2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        fh4 fh4Var = this.Q;
        if (fh4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = fg6.M0(2131750708, null);
            hxa hxaVar = fh4Var.a;
            hxaVar.setText(M0);
            hxaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = fh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        wg7 wg7Var = this.c;
        Spannable C5 = k97.C5(yx3.m(wg7Var.b, fontMetricsInt, false, null, 0), wg7Var.c, fontMetricsInt, false);
        fh4 fh4Var2 = this.Q;
        SpannableStringBuilder T2 = ul.T2(fg6.F("FilterInviteHeader", this.e.size(), C5));
        boolean z = wg7Var.n;
        hxa hxaVar2 = fh4Var2.a;
        hxaVar2.setText(T2);
        hxaVar2.s = z ? (byte) 26 : (byte) 0;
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
