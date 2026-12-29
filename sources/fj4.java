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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fj4 extends e {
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
    public gs4 S;
    public si4 T;
    public final xy3 U;
    public ome a;
    public ej4 b;
    public final sj7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public jva n;
    public int r;
    public long s;
    public long w;
    public ubf x;
    public ubf y;

    public fj4(sj7 sj7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new xy3((Object) this, (byte) 28);
        this.c = sj7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return h0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        ej4 ej4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        q0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 16));
        this.n = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        i0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ome omeVar = new ome(context, null, (byte) 7);
        this.a = omeVar;
        omeVar.setLayoutManager(new xb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        ome omeVar2 = this.a;
        ej4 ej4Var2 = new ej4(this);
        this.b = ej4Var2;
        omeVar2.setAdapter(ej4Var2);
        this.a.setOnItemClickListener(new t(this, (byte) 27));
        mk7 messagesController = getMessagesController();
        sj7 sj7Var = this.c;
        messagesController.D5(sj7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = gj3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = sj7Var.k;
            arrayList = sj7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            g0c g0cVar = (g0c) arrayList.get(i2);
            if (g0cVar != null && !gj3.B(g0cVar.id) && !arrayList2.contains(Long.valueOf(g0cVar.id))) {
                if (g0cVar.id < 0 ? ik4.r0(getMessagesController().O0(Long.valueOf(-g0cVar.id))) : false) {
                    arrayList2.add(Long.valueOf(g0cVar.id));
                    arrayList3.add(Long.valueOf(g0cVar.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            g0c g0cVar2 = (g0c) arrayList.get(i3);
            if (g0cVar2 != null && !gj3.B(g0cVar2.id) && !arrayList2.contains(Long.valueOf(g0cVar2.id)) && !arrayList3.contains(Long.valueOf(g0cVar2.id))) {
                arrayList2.add(Long.valueOf(g0cVar2.id));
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
                ej4Var = this.b;
                if (ej4Var != null) {
                    ej4Var.f();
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
        ej4Var = this.b;
        if (ej4Var != null) {
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131743250, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131743249, null);
            alertDialog$Builder.j(fj6.M0(2131754169, null), new re(this) { // from class: ri4
                public final /* synthetic */ fj4 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b3 = b2;
                    fj4 fj4Var = this.b;
                    switch (b3) {
                        case 0:
                            fj4Var.p0();
                            break;
                        default:
                            fj4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fj6.M0(2131747112, null), new re(this) { // from class: ri4
                public final /* synthetic */ fj4 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b3 = b;
                    fj4 fj4Var = this.b;
                    switch (b3) {
                        case 0:
                            fj4Var.p0();
                            break;
                        default:
                            fj4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(zeVar);
        }
        return false;
    }

    public final void i0() {
        this.n.a(this.J && !this.e.isEmpty(), true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || tL_exportedChatlistInvite.url == null || !this.J) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != tL_exportedChatlistInvite.peers.size();
        if (!z2) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(gj3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.J = false;
        i0();
    }

    public final void k0(gs4 gs4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(l0(), arrayList2.size())));
        }
        gs4Var.a(fj6.M0(arrayList.size() >= Math.min(l0(), arrayList2.size()) ? 2131751380 : 2131745193, null), new lh7((Object) this, (Object) gs4Var, z, (byte) 20));
        this.J = true;
        j0();
        i0();
        s0(true);
        t0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof sj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((sj5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int l0() {
        boolean p = getUserConfig().p();
        ss ssVar = getMessagesController().r4;
        return (p ? ssVar.u1 : ssVar.t1).f();
    }

    public final String m0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || (str = tL_exportedChatlistInvite.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void n0(int i, View view) {
        String str;
        fj4 fj4Var;
        if (getParentActivity() == null || !(view instanceof sj5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.P);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.J = true;
            i0();
            ((sj5) view).c(false, true);
            fj4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                nm.F3(i2, view, null);
                oy0.H.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    k2d b2 = getMessagesController().b2(l);
                    str = (b2 == null || !b2.bot) ? fj6.M0(2131750661, null) : fj6.M0(2131750693, null);
                } else {
                    bxb O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    String M0 = qe2.V(O0) ? qe2.t0(O0) ? fj6.M0(2131750691, null) : fj6.M0(2131750664, null) : qe2.t0(O0) ? fj6.M0(2131750680, null) : fj6.M0(2131750663, null);
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    v41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > l0()) {
                showDialog(new kb6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            fj4Var = this;
            arrayList.add(l);
            fj4Var.J = true;
            fj4Var.i0();
            ((sj5) view).c(true, true);
        }
        fj4Var.j0();
        fj4Var.s0(true);
        fj4Var.t0();
    }

    public final void o0(TLRPC.TL_error tL_error) {
        fj4 fj4Var;
        r0(false);
        this.H = false;
        if (tL_error == null) {
            fj4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new kb6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            fj4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                fj4Var.showDialog(new kb6(4, fj4Var.currentAccount, null, fj4Var.getParentActivity(), fj4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                fj4Var.showDialog(new kb6(13, fj4Var.currentAccount, null, fj4Var.getParentActivity(), fj4Var));
                return;
            }
        }
        fj4Var.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return h0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || this.H || !this.J) {
            return;
        }
        byte b = 1;
        r0(true);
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
        cvd cvdVar = new cvd();
        m5c m5cVar = new m5c();
        cvdVar.chatlist = m5cVar;
        m5cVar.filter_id = this.c.a;
        cvdVar.slug = m0();
        cvdVar.revoked = tL_exportedChatlistInvite.revoked;
        cvdVar.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            cvdVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(cvdVar, new pi4(this, b));
        ubf ubfVar = this.y;
        if (ubfVar != null) {
            ubfVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void q0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? fj6.M0(2131750627, null) : tL_exportedChatlistInvite.title;
        gva gvaVar = this.simpleActionBar;
        if (!z) {
            gvaVar.setTitle(M0);
            return;
        }
        gvaVar.getClass();
        i63 i63Var = i63.h;
        if (gvaVar.O()) {
            gvaVar.c.f(M0, false, 220L, i63Var);
        } else {
            gvaVar.setTitle(M0);
        }
    }

    public final void r0(boolean z) {
        if (!z) {
            nm.r(this.U);
        }
        jva jvaVar = this.n;
        if (jvaVar != null) {
            jvaVar.b(z);
        }
    }

    public final void s0(boolean z) {
        gs4 gs4Var = this.S;
        if (gs4Var != null) {
            ArrayList arrayList = this.e;
            gs4Var.b(arrayList.size() <= 0 ? fj6.N0("FilterInviteHeaderChatsEmpty") : fj6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(l0(), arrayList2.size());
                this.S.a(fj6.M0(!z2 ? 2131745193 : 2131751380, null), new s9f(this, z2, (byte) 19));
            } else {
                this.S.a("", null);
            }
            if (z) {
                nm.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void t0() {
        si4 si4Var = this.T;
        if (si4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = fj6.M0(2131750673, null);
            qza qzaVar = si4Var.a;
            qzaVar.setText(M0);
            qzaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = si4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        sj7 sj7Var = this.c;
        Spannable Q5 = dc7.Q5(oz3.m(sj7Var.b, fontMetricsInt, false, null, 0), sj7Var.c, fontMetricsInt, false);
        si4 si4Var2 = this.T;
        SpannableStringBuilder W2 = nm.W2(fj6.F("FilterInviteHeader", this.e.size(), Q5));
        boolean z = sj7Var.n;
        qza qzaVar2 = si4Var2.a;
        qzaVar2.setText(W2);
        qzaVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
