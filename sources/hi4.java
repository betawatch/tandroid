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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hi4 extends e {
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
    public jr4 P;
    public vh4 Q;
    public final nz3 R;
    public f1c a;
    public gi4 b;
    public final vj7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public gxa n;
    public int r;
    public long s;
    public long w;
    public cqc x;
    public cqc y;

    public hi4(vj7 vj7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new nz3((Object) this, (byte) 21);
        this.c = vj7Var;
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
            String M0 = wi6.M0(2131743312, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131743311, null);
            alertDialog$Builder.j(wi6.M0(2131754201, null), new vd(this) { // from class: uh4
                public final /* synthetic */ hi4 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar2, int i) {
                    byte b3 = b2;
                    hi4 hi4Var = this.b;
                    switch (b3) {
                        case 0:
                            hi4Var.h0();
                            break;
                        default:
                            hi4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(wi6.M0(2131747173, null), new vd(this) { // from class: uh4
                public final /* synthetic */ hi4 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar2, int i) {
                    byte b3 = b;
                    hi4 hi4Var = this.b;
                    switch (b3) {
                        case 0:
                            hi4Var.h0();
                            break;
                        default:
                            hi4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(deVar);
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
                if (!arrayList.contains(Long.valueOf(qi3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(jr4 jr4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        jr4Var.a(wi6.M0(arrayList.size() >= Math.min(d0(), arrayList2.size()) ? 2131751413 : 2131745254, null), new vh7((Object) this, (Object) jr4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof xj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((xj5) childAt).c(arrayList.contains((Long) tag), true);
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
        gi4 gi4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        i0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 16));
        this.n = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        a0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f1c f1cVar = new f1c(context, null, (byte) 7);
        this.a = f1cVar;
        f1cVar.setLayoutManager(new cc6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, n6f.c(-1.0f, -1));
        f1c f1cVar2 = this.a;
        gi4 gi4Var2 = new gi4(this);
        this.b = gi4Var2;
        f1cVar2.setAdapter(gi4Var2);
        this.a.setOnItemClickListener(new u(this, (byte) 26));
        pk7 messagesController = getMessagesController();
        vj7 vj7Var = this.c;
        messagesController.B5(vj7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = qi3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = vj7Var.k;
            arrayList = vj7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !qi3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? kj4.j0(getMessagesController().M0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !qi3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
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
                gi4Var = this.b;
                if (gi4Var != null) {
                    gi4Var.f();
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
        gi4Var = this.b;
        if (gi4Var != null) {
        }
        return this.fragmentView;
    }

    public final int d0() {
        boolean p = getUserConfig().p();
        gs gsVar = getMessagesController().n4;
        return (p ? gsVar.r1 : gsVar.q1).f();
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
        hi4 hi4Var;
        if (getParentActivity() == null || !(view instanceof xj5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.M);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.G = true;
            a0();
            ((xj5) view).c(false, true);
            hi4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                bm.E3(i2, view, null);
                cy0.E.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().Z1(l));
                    TLRPC.User Z1 = getMessagesController().Z1(l);
                    str = (Z1 == null || !Z1.bot) ? wi6.M0(2131750694, null) : wi6.M0(2131750726, null);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                    String M02 = bf2.V(M0) ? bf2.t0(M0) ? wi6.M0(2131750724, null) : wi6.M0(2131750697, null) : bf2.t0(M0) ? wi6.M0(2131750713, null) : wi6.M0(2131750696, null);
                    arrayList2.add(M0);
                    str = M02;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    j41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > d0()) {
                showDialog(new qb6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            hi4Var = this;
            arrayList.add(l);
            hi4Var.G = true;
            hi4Var.a0();
            ((xj5) view).c(true, true);
        }
        hi4Var.b0();
        hi4Var.k0(true);
        hi4Var.l0();
    }

    public final void g0(TLRPC.TL_error tL_error) {
        hi4 hi4Var;
        j0(false);
        this.E = false;
        if (tL_error == null) {
            hi4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new qb6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            hi4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                hi4Var.showDialog(new qb6(4, hi4Var.currentAccount, null, hi4Var.getParentActivity(), hi4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                hi4Var.showDialog(new qb6(13, hi4Var.currentAccount, null, hi4Var.getParentActivity(), hi4Var));
                return;
            }
        }
        hi4Var.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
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
            tL_exportedChatlistInvite.peers.add(getMessagesController().A1(((Long) arrayList.get(i)).longValue()));
            i++;
        }
        TLMethod_chatlists_editExportedInvite tLMethod_chatlists_editExportedInvite = new TLMethod_chatlists_editExportedInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tLMethod_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = this.c.a;
        tLMethod_chatlists_editExportedInvite.slug = e0();
        tLMethod_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
        tLMethod_chatlists_editExportedInvite.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tLMethod_chatlists_editExportedInvite.peers.add(getMessagesController().l1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tLMethod_chatlists_editExportedInvite, new sh4(this, b));
        cqc cqcVar = this.y;
        if (cqcVar != null) {
            cqcVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void i0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? wi6.M0(2131750660, null) : tL_exportedChatlistInvite.title;
        dxa dxaVar = this.simpleActionBar;
        if (!z) {
            dxaVar.setTitle(M0);
            return;
        }
        dxaVar.getClass();
        a73 a73Var = a73.h;
        if (dxaVar.M()) {
            dxaVar.c.f(M0, false, 220L, a73Var);
        } else {
            dxaVar.setTitle(M0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            bm.r(this.R);
        }
        gxa gxaVar = this.n;
        if (gxaVar != null) {
            gxaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        jr4 jr4Var = this.P;
        if (jr4Var != null) {
            ArrayList arrayList = this.e;
            jr4Var.b(arrayList.size() <= 0 ? wi6.N0("FilterInviteHeaderChatsEmpty") : wi6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(d0(), arrayList2.size());
                this.P.a(wi6.M0(!z2 ? 2131745254 : 2131751413, null), new ync((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                bm.k2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        vh4 vh4Var = this.Q;
        if (vh4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = wi6.M0(2131750706, null);
            j1b j1bVar = vh4Var.a;
            j1bVar.setText(M0);
            j1bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = vh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        vj7 vj7Var = this.c;
        Spannable M5 = fc7.M5(sy3.m(vj7Var.b, fontMetricsInt, false, null, 0), vj7Var.c, fontMetricsInt, false);
        vh4 vh4Var2 = this.Q;
        SpannableStringBuilder V2 = bm.V2(wi6.F("FilterInviteHeader", this.e.size(), M5));
        boolean z = vj7Var.n;
        j1b j1bVar2 = vh4Var2.a;
        j1bVar2.setText(V2);
        j1bVar2.s = z ? (byte) 26 : (byte) 0;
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
