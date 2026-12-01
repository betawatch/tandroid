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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hg4 extends e {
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
    public lp4 P;
    public vf4 Q;
    public final zw3 R;
    public utb a;
    public gg4 b;
    public final lf7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public oqa n;
    public int r;
    public long s;
    public long w;
    public vhc x;
    public vhc y;

    public hg4(lf7 lf7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.c = lf7Var;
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
            String M0 = ue6.M0(2131743480, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131743479, null);
            alertDialog$Builder.j(ue6.M0(2131754201, null), new ed(this) { // from class: uf4
                public final /* synthetic */ hg4 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void r(hd hdVar2, int i) {
                    byte b3 = b2;
                    hg4 hg4Var = this.b;
                    switch (b3) {
                        case 0:
                            hg4Var.h0();
                            break;
                        default:
                            hg4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ue6.M0(2131747297, null), new ed(this) { // from class: uf4
                public final /* synthetic */ hg4 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void r(hd hdVar2, int i) {
                    byte b3 = b;
                    hg4 hg4Var = this.b;
                    switch (b3) {
                        case 0:
                            hg4Var.h0();
                            break;
                        default:
                            hg4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(hdVar);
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
                if (!arrayList.contains(Long.valueOf(bh3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(lp4 lp4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        lp4Var.a(ue6.M0(arrayList.size() >= Math.min(d0(), arrayList2.size()) ? 2131751414 : 2131745388, null), new kd7((Object) this, (Object) lp4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof ag5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ag5) childAt).c(arrayList.contains((Long) tag), true);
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
        gg4 gg4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        i0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 15));
        this.n = this.simpleActionBar.C(1, ue6.M0(2131745664, null), null, null);
        a0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        utb utbVar = new utb(context, null, (byte) 7);
        this.a = utbVar;
        utbVar.setLayoutManager(new a86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        utb utbVar2 = this.a;
        gg4 gg4Var2 = new gg4(this);
        this.b = gg4Var2;
        utbVar2.setAdapter(gg4Var2);
        this.a.setOnItemClickListener(new u(this, (byte) 26));
        fg7 messagesController = getMessagesController();
        lf7 lf7Var = this.c;
        messagesController.y5(lf7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = bh3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = lf7Var.k;
            arrayList = lf7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !bh3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? lh4.j0(getMessagesController().M0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !bh3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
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
                gg4Var = this.b;
                if (gg4Var != null) {
                    gg4Var.f();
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
        gg4Var = this.b;
        if (gg4Var != null) {
        }
        return this.fragmentView;
    }

    public final int d0() {
        boolean p = getUserConfig().p();
        fr frVar = getMessagesController().l4;
        return (p ? frVar.l1 : frVar.k1).f();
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
        hg4 hg4Var;
        if (getParentActivity() == null || !(view instanceof ag5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.M);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.G = true;
            a0();
            ((ag5) view).c(false, true);
            hg4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                gl.B3(i2, view, null);
                jx0.E.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    str = (X1 == null || !X1.bot) ? ue6.M0(2131750695, null) : ue6.M0(2131750727, null);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                    String M02 = ae2.V(M0) ? ae2.t0(M0) ? ue6.M0(2131750725, null) : ue6.M0(2131750698, null) : ae2.t0(M0) ? ue6.M0(2131750714, null) : ue6.M0(2131750697, null);
                    arrayList2.add(M0);
                    str = M02;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    p31.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > d0()) {
                showDialog(new o76(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            hg4Var = this;
            arrayList.add(l);
            hg4Var.G = true;
            hg4Var.a0();
            ((ag5) view).c(true, true);
        }
        hg4Var.b0();
        hg4Var.k0(true);
        hg4Var.l0();
    }

    public final void g0(TLRPC.TL_error tL_error) {
        hg4 hg4Var;
        j0(false);
        this.E = false;
        if (tL_error == null) {
            hg4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new o76(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            hg4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                hg4Var.showDialog(new o76(4, hg4Var.currentAccount, null, hg4Var.getParentActivity(), hg4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                hg4Var.showDialog(new o76(13, hg4Var.currentAccount, null, hg4Var.getParentActivity(), hg4Var));
                return;
            }
        }
        hg4Var.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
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
        getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new sf4(this, b));
        vhc vhcVar = this.y;
        if (vhcVar != null) {
            vhcVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void i0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? ue6.M0(2131750661, null) : tL_exportedChatlistInvite.title;
        lqa lqaVar = this.simpleActionBar;
        if (!z) {
            lqaVar.setTitle(M0);
            return;
        }
        lqaVar.getClass();
        q53 q53Var = q53.h;
        if (lqaVar.O()) {
            lqaVar.c.e(M0, false, 220L, q53Var);
        } else {
            lqaVar.setTitle(M0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            gl.r(this.R);
        }
        oqa oqaVar = this.n;
        if (oqaVar != null) {
            oqaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        lp4 lp4Var = this.P;
        if (lp4Var != null) {
            ArrayList arrayList = this.e;
            lp4Var.b(arrayList.size() <= 0 ? ue6.N0("FilterInviteHeaderChatsEmpty") : ue6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(d0(), arrayList2.size());
                this.P.a(ue6.M0(!z2 ? 2131745388 : 2131751414, null), new cgc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                gl.h2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        vf4 vf4Var = this.Q;
        if (vf4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = ue6.M0(2131750707, null);
            sua suaVar = vf4Var.a;
            suaVar.setText(M0);
            suaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = vf4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        lf7 lf7Var = this.c;
        Spannable A5 = z77.A5(yw3.m(lf7Var.b, fontMetricsInt, false, null, 0), lf7Var.c, fontMetricsInt, false);
        vf4 vf4Var2 = this.Q;
        SpannableStringBuilder S2 = gl.S2(ue6.F("FilterInviteHeader", this.e.size(), A5));
        boolean z = lf7Var.n;
        sua suaVar2 = vf4Var2.a;
        suaVar2.setText(S2);
        suaVar2.s = z ? (byte) 26 : (byte) 0;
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
