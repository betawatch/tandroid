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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uh4 extends e {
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
    public uq4 P;
    public ih4 Q;
    public final fy3 R;
    public zwb a;
    public th4 b;
    public final qh7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public tta n;
    public int r;
    public long s;
    public long w;
    public xkc x;
    public xkc y;

    public uh4(qh7 qh7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new fy3(this, (byte) 23);
        this.c = qh7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean a0(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131743409, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131743408, null);
            alertDialog$Builder.j(jh6.M0(2131754201, null), new ud(this) { // from class: hh4
                public final /* synthetic */ uh4 b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i) {
                    byte b3 = b2;
                    uh4 uh4Var = this.b;
                    switch (b3) {
                        case 0:
                            uh4Var.i0();
                            break;
                        default:
                            uh4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(jh6.M0(2131747238, null), new ud(this) { // from class: hh4
                public final /* synthetic */ uh4 b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i) {
                    byte b3 = b;
                    uh4 uh4Var = this.b;
                    switch (b3) {
                        case 0:
                            uh4Var.i0();
                            break;
                        default:
                            uh4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(ceVar);
        }
        return false;
    }

    public final void b0() {
        this.n.a(this.G && !this.e.isEmpty(), true);
    }

    public final void c0() {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || tL_exportedChatlistInvite.url == null || !this.G) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != tL_exportedChatlistInvite.peers.size();
        if (!z2) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(fi3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.G = false;
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return a0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        th4 th4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        j0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 16));
        this.n = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        b0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        zwb zwbVar = new zwb(context, null, (byte) 7);
        this.a = zwbVar;
        zwbVar.setLayoutManager(new pa6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        zwb zwbVar2 = this.a;
        th4 th4Var2 = new th4(this);
        this.b = th4Var2;
        zwbVar2.setAdapter(th4Var2);
        this.a.setOnItemClickListener(new u(this, (byte) 26));
        li7 messagesController = getMessagesController();
        qh7 qh7Var = this.c;
        messagesController.z5(qh7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = fi3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = qh7Var.k;
            arrayList = qh7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !fi3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? yi4.k0(getMessagesController().M0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !fi3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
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
                th4Var = this.b;
                if (th4Var != null) {
                    th4Var.f();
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
        th4Var = this.b;
        if (th4Var != null) {
        }
        return this.fragmentView;
    }

    public final void d0(uq4 uq4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(e0(), arrayList2.size())));
        }
        uq4Var.a(jh6.M0(arrayList.size() >= Math.min(e0(), arrayList2.size()) ? 2131751416 : 2131745320, null), new pf7((Object) this, (Object) uq4Var, z, (byte) 19));
        this.G = true;
        c0();
        b0();
        l0(true);
        m0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof mi5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((mi5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int e0() {
        boolean p = getUserConfig().p();
        fs fsVar = getMessagesController().n4;
        return (p ? fsVar.m1 : fsVar.l1).f();
    }

    public final String f0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || (str = tL_exportedChatlistInvite.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void g0(int i, View view) {
        String str;
        uh4 uh4Var;
        if (getParentActivity() == null || !(view instanceof mi5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.M);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.G = true;
            b0();
            ((mi5) view).c(false, true);
            uh4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                am.D3(i2, view, null);
                gy0.E.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    str = (X1 == null || !X1.bot) ? jh6.M0(2131750697, null) : jh6.M0(2131750729, null);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                    String M02 = ve2.V(M0) ? ve2.t0(M0) ? jh6.M0(2131750727, null) : jh6.M0(2131750700, null) : ve2.t0(M0) ? jh6.M0(2131750716, null) : jh6.M0(2131750699, null);
                    arrayList2.add(M0);
                    str = M02;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    m41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > e0()) {
                showDialog(new da6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            uh4Var = this;
            arrayList.add(l);
            uh4Var.G = true;
            uh4Var.b0();
            ((mi5) view).c(true, true);
        }
        uh4Var.c0();
        uh4Var.l0(true);
        uh4Var.m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLRPC.TL_error tL_error) {
        uh4 uh4Var;
        k0(false);
        this.E = false;
        if (tL_error == null) {
            uh4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new da6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            uh4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                uh4Var.showDialog(new da6(4, uh4Var.currentAccount, null, uh4Var.getParentActivity(), uh4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                uh4Var.showDialog(new da6(13, uh4Var.currentAccount, null, uh4Var.getParentActivity(), uh4Var));
                return;
            }
        }
        uh4Var.finishFragment();
    }

    public final void i0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || this.E || !this.G) {
            return;
        }
        byte b = 1;
        k0(true);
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
        tL_chatlists_editExportedInvite.slug = f0();
        tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
        tL_chatlists_editExportedInvite.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new fh4(this, b));
        xkc xkcVar = this.y;
        if (xkcVar != null) {
            xkcVar.a(tL_exportedChatlistInvite);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? jh6.M0(2131750663, null) : tL_exportedChatlistInvite.title;
        qta qtaVar = this.simpleActionBar;
        if (!z) {
            qtaVar.setTitle(M0);
            return;
        }
        qtaVar.getClass();
        r63 r63Var = r63.h;
        if (qtaVar.N()) {
            qtaVar.c.e(M0, false, 220L, r63Var);
        } else {
            qtaVar.setTitle(M0);
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            am.r(this.R);
        }
        tta ttaVar = this.n;
        if (ttaVar != null) {
            ttaVar.b(z);
        }
    }

    public final void l0(boolean z) {
        uq4 uq4Var = this.P;
        if (uq4Var != null) {
            ArrayList arrayList = this.e;
            uq4Var.b(arrayList.size() <= 0 ? jh6.N0("FilterInviteHeaderChatsEmpty") : jh6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(e0(), arrayList2.size());
                this.P.a(jh6.M0(!z2 ? 2131745320 : 2131751416, null), new cjc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                am.j2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void m0() {
        ih4 ih4Var = this.Q;
        if (ih4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = jh6.M0(2131750709, null);
            xxa xxaVar = ih4Var.a;
            xxaVar.setText(M0);
            xxaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = ih4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        qh7 qh7Var = this.c;
        Spannable D5 = ca7.D5(ay3.m(qh7Var.b, fontMetricsInt, false, null, 0), qh7Var.c, fontMetricsInt, false);
        ih4 ih4Var2 = this.Q;
        SpannableStringBuilder U2 = am.U2(jh6.F("FilterInviteHeader", this.e.size(), D5));
        boolean z = qh7Var.n;
        xxa xxaVar2 = ih4Var2.a;
        xxaVar2.setText(U2);
        xxaVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return a0(z);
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
