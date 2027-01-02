// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lva {
    public final gva a;
    public final n57 b;
    public final ku1 c;
    public final w31 d;
    public final q31 e;
    public final mva f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public pta o;
    public final jva p;
    public final /* synthetic */ nva q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public lva(nva nvaVar, gva gvaVar, n57 n57Var, ku1 ku1Var, boolean z) {
        this.q = nvaVar;
        boolean z2 = false;
        z2 = false;
        jva jvaVar = new jva(this, z2 ? (byte) 1 : (byte) 0);
        this.p = jvaVar;
        this.a = gvaVar;
        this.b = n57Var;
        this.c = ku1Var;
        Context q = nva.q(ku1Var);
        q31 q31Var = new q31(q, ku1Var.Na);
        this.e = q31Var;
        q31Var.a.f(R.raw.stars_topup, 32, 32, null);
        q31Var.b.setText(d());
        u31 u31Var = new u31(ku1Var.Na, q, true, false);
        u31Var.e(md6.M0(2131744437, null));
        u31Var.b = new jva(this, (byte) 1);
        mva mvaVar = new mva(q, ku1Var.Na);
        this.f = mvaVar;
        mvaVar.b = 5000L;
        int i = eve.pj;
        iu1 iu1Var = ku1Var.Na;
        d7a d7aVar = new d7a((byte) 19);
        d7a d7aVar2 = new d7a((byte) 20);
        int P = fwe.P(i, -1, 0, 0.0f, iu1Var);
        d7aVar2.a(P, mvaVar);
        zve w = fwe.w(101, mvaVar);
        w.c(i, -1, 0, 0.0f, iu1Var);
        w.n = d7aVar;
        w.o = d7aVar2;
        w.m = false;
        w.g = P;
        u31Var.addView(mvaVar, f2i.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u31Var.e.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(30.0f), pm.M(8.0f));
        q31Var.setButton(u31Var);
        w31 b = d41.b0(ku1Var).b(q31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = jvaVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (n57Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= n57Var.k.reactions.results.size()) {
                    break;
                }
                if (n57Var.k.reactions.results.get(i2).reaction instanceof gqc) {
                    z2 = n57Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        nva nvaVar = this.q;
        int i = nvaVar.a;
        pm.r(this.p);
        this.j = true;
        this.d.b();
        pta ptaVar = this.o;
        if (ptaVar != null) {
            ptaVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        n57 n57Var = this.b;
        n57Var.f(i2, c, z);
        nvaVar.g -= this.h;
        jq7.f(i).k(jq7.E3, new Object[0]);
        jq7.f(i).k(jq7.q1, Long.valueOf(n57.E0(n57Var.k)), Integer.valueOf(n57Var.j1()), n57Var.k.reactions);
        if (nvaVar.B == this) {
            nvaVar.B = null;
        }
    }

    public final void b() {
        n57 n57Var;
        String str;
        int i = jq7.E3;
        pm.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            nva nvaVar = this.q;
            nvaVar.g -= this.h;
            jq7.f(nvaVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            nva v = nva.v(this.q.a, false);
            rd7 w1 = rd7.w1(this.q.a);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
            long j = this.h;
            if (!v.e || v.n(null, false, false).amount >= j) {
                this.i = true;
                ffe ffeVar = new ffe();
                ffeVar.peer = w1.n1(this.a.a);
                ffeVar.msg_id = this.a.b;
                ffeVar.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                ffeVar.count = (int) this.h;
                long c = c();
                if (c == 0 || c == yhf.h(this.q.a).e()) {
                    ffeVar.isPrivate = new olc();
                } else if (c == 2666000) {
                    ffeVar.isPrivate = new nlc();
                } else {
                    plc plcVar = new plc();
                    plcVar.peer = w1.n1(c);
                    ffeVar.isPrivate = plcVar;
                }
                this.q.L();
                connectionsManager.sendRequest(ffeVar, new r97(this, w1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                nva nvaVar2 = this.q;
                nvaVar2.g = 0L;
                jq7.f(nvaVar2.a).k(i, new Object[0]);
                jq7.f(this.q.a).k(jq7.q1, Long.valueOf(n57.E0(this.b.k)), Integer.valueOf(this.b.j1()), this.b.k.reactions);
                long j2 = this.a.a;
                ku1 ku1Var = this.c;
                if (j2 >= 0) {
                    str = hif.l(ku1Var.getMessagesController().b2(Long.valueOf(this.a.a)));
                } else {
                    jlb O0 = ku1Var.getMessagesController().O0(Long.valueOf(-this.a.a));
                    str = O0 == null ? "" : O0.title;
                }
                String str2 = str;
                Context parentActivity = this.c.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                new dxa(parentActivity, this.c.getResourceProvider(), j, 5, str2, new kva(this, j, b), 0L).show();
            }
        }
        this.d.b();
        pta ptaVar = this.o;
        if (ptaVar != null && (n57Var = this.b) != null && n57Var.j1() == ptaVar.c) {
            this.o.c();
        }
        nva nvaVar3 = this.q;
        if (nvaVar3.B == this) {
            nvaVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? md6.M0(2131744443, null) : (c() == 0 || c() == yhf.h(this.q.a).e()) ? md6.M0(2131744439, null) : md6.a0(null, null, 2131744438, pth.s(c()));
    }
}
