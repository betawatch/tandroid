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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ig4 extends e {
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
    public mp4 P;
    public wf4 Q;
    public final px3 R;
    public stb a;
    public hg4 b;
    public final lf7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public nqa n;
    public int r;
    public long s;
    public long w;
    public shc x;
    public shc y;

    public ig4(lf7 lf7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new px3(this, (byte) 21);
        this.c = lf7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Y(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ve6.M0(2131743482, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131743481, null);
            alertDialog$Builder.j(ve6.M0(2131754201, null), new ed(this) { // from class: vf4
                public final /* synthetic */ ig4 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void r(hd hdVar2, int i) {
                    byte b3 = b2;
                    ig4 ig4Var = this.b;
                    switch (b3) {
                        case 0:
                            ig4Var.g0();
                            break;
                        default:
                            ig4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ve6.M0(2131747299, null), new ed(this) { // from class: vf4
                public final /* synthetic */ ig4 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void r(hd hdVar2, int i) {
                    byte b3 = b;
                    ig4 ig4Var = this.b;
                    switch (b3) {
                        case 0:
                            ig4Var.g0();
                            break;
                        default:
                            ig4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(hdVar);
        }
        return false;
    }

    public final void Z() {
        this.n.a(this.G && !this.e.isEmpty(), true);
    }

    public final void a0() {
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
        Z();
    }

    public final void b0(mp4 mp4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(c0(), arrayList2.size())));
        }
        mp4Var.a(ve6.M0(arrayList.size() >= Math.min(c0(), arrayList2.size()) ? 2131751414 : 2131745390, null), new kd7((Object) this, (Object) mp4Var, z, (byte) 19));
        this.G = true;
        a0();
        Z();
        j0(true);
        k0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof bg5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((bg5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int c0() {
        boolean p = getUserConfig().p();
        fr frVar = getMessagesController().l4;
        return (p ? frVar.l1 : frVar.k1).f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return Y(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        hg4 hg4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        h0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 15));
        this.n = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        Z();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        stb stbVar = new stb(context, null, (byte) 7);
        this.a = stbVar;
        stbVar.setLayoutManager(new b86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        stb stbVar2 = this.a;
        hg4 hg4Var2 = new hg4(this);
        this.b = hg4Var2;
        stbVar2.setAdapter(hg4Var2);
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
                if (dialog.id < 0 ? mh4.i0(getMessagesController().M0(Long.valueOf(-dialog.id))) : false) {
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
                hg4Var = this.b;
                if (hg4Var != null) {
                    hg4Var.f();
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
        hg4Var = this.b;
        if (hg4Var != null) {
        }
        return this.fragmentView;
    }

    public final String d0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || (str = tL_exportedChatlistInvite.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void e0(int i, View view) {
        String str;
        ig4 ig4Var;
        if (getParentActivity() == null || !(view instanceof bg5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.M);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.G = true;
            Z();
            ((bg5) view).c(false, true);
            ig4Var = this;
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
                    str = (X1 == null || !X1.bot) ? ve6.M0(2131750695, null) : ve6.M0(2131750727, null);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                    String M02 = ae2.V(M0) ? ae2.t0(M0) ? ve6.M0(2131750725, null) : ve6.M0(2131750698, null) : ae2.t0(M0) ? ve6.M0(2131750714, null) : ve6.M0(2131750697, null);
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
            if (arrayList.size() + 1 > c0()) {
                showDialog(new p76(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            ig4Var = this;
            arrayList.add(l);
            ig4Var.G = true;
            ig4Var.Z();
            ((bg5) view).c(true, true);
        }
        ig4Var.a0();
        ig4Var.j0(true);
        ig4Var.k0();
    }

    public final void f0(TLRPC.TL_error tL_error) {
        ig4 ig4Var;
        i0(false);
        this.E = false;
        if (tL_error == null) {
            ig4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new p76(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            ig4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                ig4Var.showDialog(new p76(4, ig4Var.currentAccount, null, ig4Var.getParentActivity(), ig4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                ig4Var.showDialog(new p76(13, ig4Var.currentAccount, null, ig4Var.getParentActivity(), ig4Var));
                return;
            }
        }
        ig4Var.finishFragment();
    }

    public final void g0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || this.E || !this.G) {
            return;
        }
        byte b = 1;
        i0(true);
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
        tL_chatlists_editExportedInvite.slug = d0();
        tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
        tL_chatlists_editExportedInvite.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new tf4(this, b));
        shc shcVar = this.y;
        if (shcVar != null) {
            shcVar.a(tL_exportedChatlistInvite);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? ve6.M0(2131750661, null) : tL_exportedChatlistInvite.title;
        kqa kqaVar = this.simpleActionBar;
        if (!z) {
            kqaVar.setTitle(M0);
            return;
        }
        kqaVar.getClass();
        q53 q53Var = q53.h;
        if (kqaVar.O()) {
            kqaVar.c.e(M0, false, 220L, q53Var);
        } else {
            kqaVar.setTitle(M0);
        }
    }

    public final void i0(boolean z) {
        if (!z) {
            gl.r(this.R);
        }
        nqa nqaVar = this.n;
        if (nqaVar != null) {
            nqaVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        mp4 mp4Var = this.P;
        if (mp4Var != null) {
            ArrayList arrayList = this.e;
            mp4Var.b(arrayList.size() <= 0 ? ve6.N0("FilterInviteHeaderChatsEmpty") : ve6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(c0(), arrayList2.size());
                this.P.a(ve6.M0(!z2 ? 2131745390 : 2131751414, null), new agc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                gl.h2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void k0() {
        wf4 wf4Var = this.Q;
        if (wf4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = ve6.M0(2131750707, null);
            rua ruaVar = wf4Var.a;
            ruaVar.setText(M0);
            ruaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = wf4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        lf7 lf7Var = this.c;
        Spannable A5 = a87.A5(zw3.m(lf7Var.b, fontMetricsInt, false, null, 0), lf7Var.c, fontMetricsInt, false);
        wf4 wf4Var2 = this.Q;
        SpannableStringBuilder S2 = gl.S2(ve6.F("FilterInviteHeader", this.e.size(), A5));
        boolean z = lf7Var.n;
        rua ruaVar2 = wf4Var2.a;
        ruaVar2.setText(S2);
        ruaVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return Y(z);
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
