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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ej4 extends e {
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
    public fs4 S;
    public ri4 T;
    public final wy3 U;
    public qje a;
    public dj4 b;
    public final ni7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public pta n;
    public int r;
    public long s;
    public long w;
    public d8f x;
    public d8f y;

    public ej4(ni7 ni7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new wy3((Object) this, (byte) 28);
        this.c = ni7Var;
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
        dj4 dj4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        q0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 16));
        this.n = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        i0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qje qjeVar = new qje(context, null, (byte) 7);
        this.a = qjeVar;
        qjeVar.setLayoutManager(new tb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        qje qjeVar2 = this.a;
        dj4 dj4Var2 = new dj4(this);
        this.b = dj4Var2;
        qjeVar2.setAdapter(dj4Var2);
        this.a.setOnItemClickListener(new t(this, (byte) 27));
        gj7 messagesController = getMessagesController();
        ni7 ni7Var = this.c;
        messagesController.F5(ni7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = fj3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = ni7Var.k;
            arrayList = ni7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            yxb yxbVar = (yxb) arrayList.get(i2);
            if (yxbVar != null && !fj3.B(yxbVar.id) && !arrayList2.contains(Long.valueOf(yxbVar.id))) {
                if (yxbVar.id < 0 ? hk4.r0(getMessagesController().O0(Long.valueOf(-yxbVar.id))) : false) {
                    arrayList2.add(Long.valueOf(yxbVar.id));
                    arrayList3.add(Long.valueOf(yxbVar.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            yxb yxbVar2 = (yxb) arrayList.get(i3);
            if (yxbVar2 != null && !fj3.B(yxbVar2.id) && !arrayList2.contains(Long.valueOf(yxbVar2.id)) && !arrayList3.contains(Long.valueOf(yxbVar2.id))) {
                arrayList2.add(Long.valueOf(yxbVar2.id));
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
                dj4Var = this.b;
                if (dj4Var != null) {
                    dj4Var.f();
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
        dj4Var = this.b;
        if (dj4Var != null) {
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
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
            String M0 = ki6.M0(2131743284, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131743283, null);
            alertDialog$Builder.j(ki6.M0(2131754169, null), new re(this) { // from class: qi4
                public final /* synthetic */ ej4 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b3 = b2;
                    ej4 ej4Var = this.b;
                    switch (b3) {
                        case 0:
                            ej4Var.p0();
                            break;
                        default:
                            ej4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ki6.M0(2131747145, null), new re(this) { // from class: qi4
                public final /* synthetic */ ej4 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b3 = b;
                    ej4 ej4Var = this.b;
                    switch (b3) {
                        case 0:
                            ej4Var.p0();
                            break;
                        default:
                            ej4Var.finishFragment();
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
                if (!arrayList.contains(Long.valueOf(fj3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void k0(fs4 fs4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(l0(), arrayList2.size())));
        }
        fs4Var.a(ki6.M0(arrayList.size() >= Math.min(l0(), arrayList2.size()) ? 2131751380 : 2131745226, null), new eg7((Object) this, (Object) fs4Var, z, (byte) 20));
        this.J = true;
        j0();
        i0();
        s0(true);
        t0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof qj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((qj5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int l0() {
        boolean p = getUserConfig().p();
        ss ssVar = getMessagesController().r4;
        return (p ? ssVar.s1 : ssVar.r1).f();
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
        ej4 ej4Var;
        if (getParentActivity() == null || !(view instanceof qj5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.P);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.J = true;
            i0();
            ((qj5) view).c(false, true);
            ej4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                nm.F3(i2, view, null);
                oy0.H.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    qzc b2 = getMessagesController().b2(l);
                    str = (b2 == null || !b2.bot) ? ki6.M0(2131750661, null) : ki6.M0(2131750693, null);
                } else {
                    tub O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    String M0 = pe2.V(O0) ? pe2.t0(O0) ? ki6.M0(2131750691, null) : ki6.M0(2131750664, null) : pe2.t0(O0) ? ki6.M0(2131750680, null) : ki6.M0(2131750663, null);
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    u41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > l0()) {
                showDialog(new gb6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            ej4Var = this;
            arrayList.add(l);
            ej4Var.J = true;
            ej4Var.i0();
            ((qj5) view).c(true, true);
        }
        ej4Var.j0();
        ej4Var.s0(true);
        ej4Var.t0();
    }

    public final void o0(TLRPC.TL_error tL_error) {
        ej4 ej4Var;
        r0(false);
        this.H = false;
        if (tL_error == null) {
            ej4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new gb6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            ej4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                ej4Var.showDialog(new gb6(4, ej4Var.currentAccount, null, ej4Var.getParentActivity(), ej4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                ej4Var.showDialog(new gb6(13, ej4Var.currentAccount, null, ej4Var.getParentActivity(), ej4Var));
                return;
            }
        }
        ej4Var.finishFragment();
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
        hsd hsdVar = new hsd();
        v2c v2cVar = new v2c();
        hsdVar.chatlist = v2cVar;
        v2cVar.filter_id = this.c.a;
        hsdVar.slug = m0();
        hsdVar.revoked = tL_exportedChatlistInvite.revoked;
        hsdVar.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hsdVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(hsdVar, new oi4(this, b));
        d8f d8fVar = this.y;
        if (d8fVar != null) {
            d8fVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void q0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? ki6.M0(2131750627, null) : tL_exportedChatlistInvite.title;
        mta mtaVar = this.simpleActionBar;
        if (!z) {
            mtaVar.setTitle(M0);
            return;
        }
        mtaVar.getClass();
        h63 h63Var = h63.h;
        if (mtaVar.O()) {
            mtaVar.c.f(M0, false, 220L, h63Var);
        } else {
            mtaVar.setTitle(M0);
        }
    }

    public final void r0(boolean z) {
        if (!z) {
            nm.r(this.U);
        }
        pta ptaVar = this.n;
        if (ptaVar != null) {
            ptaVar.b(z);
        }
    }

    public final void s0(boolean z) {
        fs4 fs4Var = this.S;
        if (fs4Var != null) {
            ArrayList arrayList = this.e;
            fs4Var.b(arrayList.size() <= 0 ? ki6.N0("FilterInviteHeaderChatsEmpty") : ki6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(l0(), arrayList2.size());
                this.S.a(ki6.M0(!z2 ? 2131745226 : 2131751380, null), new a6f(this, z2, (byte) 19));
            } else {
                this.S.a("", null);
            }
            if (z) {
                nm.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void t0() {
        ri4 ri4Var = this.T;
        if (ri4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = ki6.M0(2131750673, null);
            vxa vxaVar = ri4Var.a;
            vxaVar.setText(M0);
            vxaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = ri4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ni7 ni7Var = this.c;
        Spannable P5 = xa7.P5(nz3.m(ni7Var.b, fontMetricsInt, false, null, 0), ni7Var.c, fontMetricsInt, false);
        ri4 ri4Var2 = this.T;
        SpannableStringBuilder W2 = nm.W2(ki6.F("FilterInviteHeader", this.e.size(), P5));
        boolean z = ni7Var.n;
        vxa vxaVar2 = ri4Var2.a;
        vxaVar2.setText(W2);
        vxaVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
