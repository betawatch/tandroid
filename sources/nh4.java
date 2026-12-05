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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nh4 extends e {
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
    public oq4 P;
    public bh4 Q;
    public final zx3 R;
    public bwb a;
    public mh4 b;
    public final qg7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public qsa n;
    public int r;
    public long s;
    public long w;
    public fkc x;
    public fkc y;

    public nh4(qg7 qg7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new zx3(this, (byte) 23);
        this.c = qg7Var;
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
            String M0 = ag6.M0(2131743431, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131743430, null);
            alertDialog$Builder.j(ag6.M0(2131754201, null), new nd(this) { // from class: ah4
                public final /* synthetic */ nh4 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
                    byte b3 = b2;
                    nh4 nh4Var = this.b;
                    switch (b3) {
                        case 0:
                            nh4Var.h0();
                            break;
                        default:
                            nh4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ag6.M0(2131747254, null), new nd(this) { // from class: ah4
                public final /* synthetic */ nh4 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
                    byte b3 = b;
                    nh4 nh4Var = this.b;
                    switch (b3) {
                        case 0:
                            nh4Var.h0();
                            break;
                        default:
                            nh4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(qdVar);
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
                if (!arrayList.contains(Long.valueOf(uh3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(oq4 oq4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        oq4Var.a(ag6.M0(arrayList.size() >= Math.min(d0(), arrayList2.size()) ? 2131751414 : 2131745342, null), new re7((Object) this, (Object) oq4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof dh5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((dh5) childAt).c(arrayList.contains((Long) tag), true);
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
        mh4 mh4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        i0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 15));
        this.n = this.simpleActionBar.C(1, ag6.M0(2131745618, null), null, null);
        a0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bwb bwbVar = new bwb(context, null, (byte) 7);
        this.a = bwbVar;
        bwbVar.setLayoutManager(new g96(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
        bwb bwbVar2 = this.a;
        mh4 mh4Var2 = new mh4(this);
        this.b = mh4Var2;
        bwbVar2.setAdapter(mh4Var2);
        this.a.setOnItemClickListener(new u(this, (byte) 26));
        kh7 messagesController = getMessagesController();
        qg7 qg7Var = this.c;
        messagesController.z5(qg7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = uh3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = qg7Var.k;
            arrayList = qg7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !uh3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? ri4.j0(getMessagesController().M0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !uh3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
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
                mh4Var = this.b;
                if (mh4Var != null) {
                    mh4Var.f();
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
        mh4Var = this.b;
        if (mh4Var != null) {
        }
        return this.fragmentView;
    }

    public final int d0() {
        boolean p = getUserConfig().p();
        tr trVar = getMessagesController().n4;
        return (p ? trVar.n1 : trVar.m1).f();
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
        nh4 nh4Var;
        if (getParentActivity() == null || !(view instanceof dh5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.M);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.G = true;
            a0();
            ((dh5) view).c(false, true);
            nh4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                pl.C3(i2, view, null);
                wx0.E.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    str = (X1 == null || !X1.bot) ? ag6.M0(2131750695, null) : ag6.M0(2131750727, null);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                    String M02 = ne2.V(M0) ? ne2.t0(M0) ? ag6.M0(2131750725, null) : ag6.M0(2131750698, null) : ne2.t0(M0) ? ag6.M0(2131750714, null) : ag6.M0(2131750697, null);
                    arrayList2.add(M0);
                    str = M02;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    c41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > d0()) {
                showDialog(new u86(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            nh4Var = this;
            arrayList.add(l);
            nh4Var.G = true;
            nh4Var.a0();
            ((dh5) view).c(true, true);
        }
        nh4Var.b0();
        nh4Var.k0(true);
        nh4Var.l0();
    }

    public final void g0(TLRPC.TL_error tL_error) {
        nh4 nh4Var;
        j0(false);
        this.E = false;
        if (tL_error == null) {
            nh4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new u86(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            nh4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                nh4Var.showDialog(new u86(4, nh4Var.currentAccount, null, nh4Var.getParentActivity(), nh4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                nh4Var.showDialog(new u86(13, nh4Var.currentAccount, null, nh4Var.getParentActivity(), nh4Var));
                return;
            }
        }
        nh4Var.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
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
        getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new yg4(this, b));
        fkc fkcVar = this.y;
        if (fkcVar != null) {
            fkcVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void i0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? ag6.M0(2131750661, null) : tL_exportedChatlistInvite.title;
        nsa nsaVar = this.simpleActionBar;
        if (!z) {
            nsaVar.setTitle(M0);
            return;
        }
        nsaVar.getClass();
        j63 j63Var = j63.h;
        if (nsaVar.N()) {
            nsaVar.c.e(M0, false, 220L, j63Var);
        } else {
            nsaVar.setTitle(M0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            pl.r(this.R);
        }
        qsa qsaVar = this.n;
        if (qsaVar != null) {
            qsaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        oq4 oq4Var = this.P;
        if (oq4Var != null) {
            ArrayList arrayList = this.e;
            oq4Var.b(arrayList.size() <= 0 ? ag6.N0("FilterInviteHeaderChatsEmpty") : ag6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(d0(), arrayList2.size());
                this.P.a(ag6.M0(!z2 ? 2131745342 : 2131751414, null), new mic((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                pl.i2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        bh4 bh4Var = this.Q;
        if (bh4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = ag6.M0(2131750707, null);
            ywa ywaVar = bh4Var.a;
            ywaVar.setText(M0);
            ywaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = bh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        qg7 qg7Var = this.c;
        Spannable C5 = e97.C5(ux3.m(qg7Var.b, fontMetricsInt, false, null, 0), qg7Var.c, fontMetricsInt, false);
        bh4 bh4Var2 = this.Q;
        SpannableStringBuilder T2 = pl.T2(ag6.F("FilterInviteHeader", this.e.size(), C5));
        boolean z = qg7Var.n;
        ywa ywaVar2 = bh4Var2.a;
        ywaVar2.setText(T2);
        ywaVar2.s = z ? (byte) 26 : (byte) 0;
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
