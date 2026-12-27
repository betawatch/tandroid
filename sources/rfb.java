// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rfb {
    public final mfb a;
    public final hh7 b;
    public final qx1 c;
    public final p51 d;
    public final j51 e;
    public final sfb f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public vdb o;
    public final pfb p;
    public final /* synthetic */ tfb q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public rfb(tfb tfbVar, mfb mfbVar, hh7 hh7Var, qx1 qx1Var, boolean z) {
        this.q = tfbVar;
        boolean z2 = false;
        z2 = false;
        pfb pfbVar = new pfb(this, z2 ? (byte) 1 : (byte) 0);
        this.p = pfbVar;
        this.a = mfbVar;
        this.b = hh7Var;
        this.c = qx1Var;
        Context q = tfb.q(qx1Var);
        j51 j51Var = new j51(q, qx1Var.Na);
        this.e = j51Var;
        j51Var.a.f(R.raw.stars_topup, 32, 32, null);
        j51Var.b.setText(d());
        n51 n51Var = new n51(qx1Var.Na, q, true, false);
        n51Var.e(oo6.M0(2131744476, null));
        n51Var.b = new pfb(this, (byte) 1);
        sfb sfbVar = new sfb(q, qx1Var.Na);
        this.f = sfbVar;
        sfbVar.b = 5000L;
        int i = fqd.pj;
        ox1 ox1Var = qx1Var.Na;
        pfa pfaVar = new pfa((byte) 20);
        pfa pfaVar2 = new pfa((byte) 21);
        int P = hrd.P(i, -1, 0, 0.0f, ox1Var);
        pfaVar2.d(P, sfbVar);
        brd w = hrd.w(101, sfbVar);
        w.c(i, -1, 0, 0.0f, ox1Var);
        w.n = pfaVar;
        w.o = pfaVar2;
        w.m = false;
        w.g = P;
        n51Var.addView(sfbVar, hyg.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        n51Var.e.setPadding(an.M(12.0f), an.M(8.0f), an.M(30.0f), an.M(8.0f));
        j51Var.setButton(n51Var);
        p51 b = w51.b0(qx1Var).b(j51Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = pfbVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (hh7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= hh7Var.k.reactions.results.size()) {
                    break;
                }
                if (hh7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = hh7Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        tfb tfbVar = this.q;
        int i = tfbVar.a;
        an.r(this.p);
        this.j = true;
        this.d.b();
        vdb vdbVar = this.o;
        if (vdbVar != null) {
            vdbVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        hh7 hh7Var = this.b;
        hh7Var.f(i2, c, z);
        tfbVar.g -= this.h;
        q28.f(i).k(q28.E3, new Object[0]);
        q28.f(i).k(q28.q1, Long.valueOf(hh7.E0(hh7Var.k)), Integer.valueOf(hh7Var.i1()), hh7Var.k.reactions);
        if (tfbVar.B == this) {
            tfbVar.B = null;
        }
    }

    public final void b() {
        hh7 hh7Var;
        String str;
        int i = q28.E3;
        an.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            tfb tfbVar = this.q;
            tfbVar.g -= this.h;
            q28.f(tfbVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            tfb v = tfb.v(this.q.a, false);
            wp7 w1 = wp7.w1(this.q.a);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
            long j = this.h;
            if (!v.e || v.n(null, false, false).amount >= j) {
                this.i = true;
                r9d r9dVar = new r9d();
                r9dVar.peer = w1.n1(this.a.a);
                r9dVar.msg_id = this.a.b;
                r9dVar.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                r9dVar.count = (int) this.h;
                long c = c();
                if (c == 0 || c == aee.h(this.q.a).e()) {
                    r9dVar.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    r9dVar.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    r9dVar.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = w1.n1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(r9dVar, new kl7(this, w1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                tfb tfbVar2 = this.q;
                tfbVar2.g = 0L;
                q28.f(tfbVar2.a).k(i, new Object[0]);
                q28.f(this.q.a).k(q28.q1, Long.valueOf(hh7.E0(this.b.k)), Integer.valueOf(this.b.i1()), this.b.k.reactions);
                long j2 = this.a.a;
                qx1 qx1Var = this.c;
                if (j2 >= 0) {
                    str = nee.l(qx1Var.getMessagesController().b2(Long.valueOf(this.a.a)));
                } else {
                    TLRPC.Chat O0 = qx1Var.getMessagesController().O0(Long.valueOf(-this.a.a));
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
                new mhb(parentActivity, this.c.getResourceProvider(), j, 5, str2, new qfb(this, j, b), 0L).show();
            }
        }
        this.d.b();
        vdb vdbVar = this.o;
        if (vdbVar != null && (hh7Var = this.b) != null && hh7Var.i1() == vdbVar.c) {
            this.o.c();
        }
        tfb tfbVar3 = this.q;
        if (tfbVar3.B == this) {
            tfbVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? oo6.M0(2131744482, null) : (c() == 0 || c() == aee.h(this.q.a).e()) ? oo6.M0(2131744478, null) : oo6.a0(null, null, 2131744477, cm3.s(c()));
    }
}
