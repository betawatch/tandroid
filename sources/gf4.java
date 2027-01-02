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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gf4 extends e {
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
    public yn4 S;
    public ve4 T;
    public final mw3 U;
    public tve a;
    public xc b;
    public final xc7 c;
    public final hvb d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public vja n;
    public int r;
    public long s;
    public long w;
    public xjf x;
    public xjf y;

    public gf4(xc7 xc7Var, hvb hvbVar) {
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
        this.U = new mw3((Object) this, (byte) 25);
        this.c = xc7Var;
        this.d = hvbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return e0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        xc xcVar;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        p0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 17));
        this.n = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        g0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        tve tveVar = new tve(context, null, (byte) 7);
        this.a = tveVar;
        tveVar.setLayoutManager(new h66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        tve tveVar2 = this.a;
        xc xcVar2 = new xc(this, (byte) 9);
        this.b = xcVar2;
        tveVar2.setAdapter(xcVar2);
        this.a.setOnItemClickListener(new t(this, (byte) 27));
        rd7 messagesController = getMessagesController();
        xc7 xc7Var = this.c;
        messagesController.D5(xc7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        hvb hvbVar = this.d;
        if (hvbVar != null) {
            for (int i = 0; i < hvbVar.peers.size(); i++) {
                long n = pth.n(hvbVar.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = xc7Var.k;
            arrayList = xc7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            krb krbVar = (krb) arrayList.get(i2);
            if (krbVar != null && !pth.B(krbVar.id) && !arrayList2.contains(Long.valueOf(krbVar.id))) {
                if (krbVar.id < 0 ? fg4.r0(getMessagesController().O0(Long.valueOf(-krbVar.id))) : false) {
                    arrayList2.add(Long.valueOf(krbVar.id));
                    arrayList3.add(Long.valueOf(krbVar.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            krb krbVar2 = (krb) arrayList.get(i3);
            if (krbVar2 != null && !pth.B(krbVar2.id) && !arrayList2.contains(Long.valueOf(krbVar2.id)) && !arrayList3.contains(Long.valueOf(krbVar2.id))) {
                arrayList2.add(Long.valueOf(krbVar2.id));
            }
        }
        this.K = 1;
        if (hvbVar != null) {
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
                xcVar = this.b;
                if (xcVar != null) {
                    xcVar.f();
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
        xcVar = this.b;
        if (xcVar != null) {
        }
        return this.fragmentView;
    }

    public final boolean e0(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131743186, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131743185, null);
            alertDialog$Builder.j(md6.M0(2131754169, null), new te(this) { // from class: ue4
                public final /* synthetic */ gf4 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i) {
                    byte b3 = b2;
                    gf4 gf4Var = this.b;
                    switch (b3) {
                        case 0:
                            gf4Var.n0();
                            break;
                        default:
                            gf4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(md6.M0(2131747112, null), new te(this) { // from class: ue4
                public final /* synthetic */ gf4 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i) {
                    byte b3 = b;
                    gf4 gf4Var = this.b;
                    switch (b3) {
                        case 0:
                            gf4Var.n0();
                            break;
                        default:
                            gf4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(bfVar);
        }
        return false;
    }

    public final void g0() {
        this.n.a(this.J && !this.e.isEmpty(), true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        hvb hvbVar = this.d;
        if (hvbVar == null || hvbVar.url == null || !this.J) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != hvbVar.peers.size();
        if (!z2) {
            for (int i = 0; i < hvbVar.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(pth.n(hvbVar.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.J = false;
        g0();
    }

    public final void i0(yn4 yn4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(j0(), arrayList2.size())));
        }
        yn4Var.a(md6.M0(arrayList.size() >= Math.min(j0(), arrayList2.size()) ? 2131751380 : 2131745193, null), new xa7((Object) this, (Object) yn4Var, z, (byte) 20));
        this.J = true;
        h0();
        g0();
        s0(true);
        t0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof xe5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((xe5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j0() {
        boolean p = getUserConfig().p();
        us usVar = getMessagesController().r4;
        return (p ? usVar.u1 : usVar.t1).f();
    }

    public final String k0() {
        String str;
        hvb hvbVar = this.d;
        if (hvbVar == null || (str = hvbVar.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void l0(int i, View view) {
        String str;
        gf4 gf4Var;
        if (getParentActivity() == null || !(view instanceof xe5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.P);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.J = true;
            g0();
            ((xe5) view).c(false, true);
            gf4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                pm.F3(i2, view, null);
                yx0.H.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    w8d b2 = getMessagesController().b2(l);
                    str = (b2 == null || !b2.bot) ? md6.M0(2131750661, null) : md6.M0(2131750693, null);
                } else {
                    jlb O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    String M0 = lc2.V(O0) ? lc2.t0(O0) ? md6.M0(2131750691, null) : md6.M0(2131750664, null) : lc2.t0(O0) ? md6.M0(2131750680, null) : md6.M0(2131750663, null);
                    arrayList2.add(O0);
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
            if (arrayList.size() + 1 > j0()) {
                showDialog(new u56(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            gf4Var = this;
            arrayList.add(l);
            gf4Var.J = true;
            gf4Var.g0();
            ((xe5) view).c(true, true);
        }
        gf4Var.h0();
        gf4Var.s0(true);
        gf4Var.t0();
    }

    public final void m0(bvb bvbVar) {
        gf4 gf4Var;
        r0(false);
        this.H = false;
        if (bvbVar == null) {
            gf4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(bvbVar.text)) {
                showDialog(new u56(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            gf4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(bvbVar.text)) {
                gf4Var.showDialog(new u56(4, gf4Var.currentAccount, null, gf4Var.getParentActivity(), gf4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(bvbVar.text)) {
                gf4Var.showDialog(new u56(13, gf4Var.currentAccount, null, gf4Var.getParentActivity(), gf4Var));
                return;
            }
        }
        gf4Var.finishFragment();
    }

    public final void n0() {
        ArrayList arrayList;
        hvb hvbVar = this.d;
        if (hvbVar == null || this.H || !this.J) {
            return;
        }
        byte b = 1;
        r0(true);
        this.H = true;
        hvbVar.peers.clear();
        int i = 0;
        while (true) {
            arrayList = this.e;
            if (i >= arrayList.size()) {
                break;
            }
            hvbVar.peers.add(getMessagesController().C1(((Long) arrayList.get(i)).longValue()));
            i++;
        }
        j4e j4eVar = new j4e();
        vyb vybVar = new vyb();
        j4eVar.chatlist = vybVar;
        vybVar.filter_id = this.c.a;
        j4eVar.slug = k0();
        j4eVar.revoked = hvbVar.revoked;
        j4eVar.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            j4eVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(j4eVar, new se4(this, b));
        xjf xjfVar = this.y;
        if (xjfVar != null) {
            xjfVar.a(hvbVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return e0(z);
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
        hvb hvbVar = this.d;
        String M0 = TextUtils.isEmpty(hvbVar == null ? null : hvbVar.title) ? md6.M0(2131750627, null) : hvbVar.title;
        sja sjaVar = this.simpleActionBar;
        if (!z) {
            sjaVar.setTitle(M0);
            return;
        }
        sjaVar.getClass();
        q33 q33Var = q33.h;
        if (sjaVar.O()) {
            sjaVar.c.f(M0, false, 220L, q33Var);
        } else {
            sjaVar.setTitle(M0);
        }
    }

    public final void r0(boolean z) {
        if (!z) {
            pm.r(this.U);
        }
        vja vjaVar = this.n;
        if (vjaVar != null) {
            vjaVar.b(z);
        }
    }

    public final void s0(boolean z) {
        yn4 yn4Var = this.S;
        if (yn4Var != null) {
            ArrayList arrayList = this.e;
            yn4Var.b(arrayList.size() <= 0 ? md6.N0("FilterInviteHeaderChatsEmpty") : md6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(j0(), arrayList2.size());
                this.S.a(md6.M0(!z2 ? 2131745193 : 2131751380, null), new xhf(this, z2, (byte) 19));
            } else {
                this.S.a("", null);
            }
            if (z) {
                pm.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void t0() {
        ve4 ve4Var = this.T;
        if (ve4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = md6.M0(2131750673, null);
            coa coaVar = ve4Var.a;
            coaVar.setText(M0);
            coaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = ve4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        xc7 xc7Var = this.c;
        Spannable Q5 = n57.Q5(lw3.m(xc7Var.b, fontMetricsInt, false, null, 0), xc7Var.c, fontMetricsInt, false);
        ve4 ve4Var2 = this.T;
        SpannableStringBuilder W2 = pm.W2(md6.F("FilterInviteHeader", this.e.size(), Q5));
        boolean z = xc7Var.n;
        coa coaVar2 = ve4Var2.a;
        coaVar2.setText(W2);
        coaVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
