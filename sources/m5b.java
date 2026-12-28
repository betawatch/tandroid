// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m5b {
    public final h5b a;
    public final xa7 b;
    public final yv1 c;
    public final n41 d;
    public final h41 e;
    public final n5b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public q3b o;
    public final k5b p;
    public final /* synthetic */ o5b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public m5b(o5b o5bVar, h5b h5bVar, xa7 xa7Var, yv1 yv1Var, boolean z) {
        this.q = o5bVar;
        boolean z2 = false;
        z2 = false;
        k5b k5bVar = new k5b(this, z2 ? (byte) 1 : (byte) 0);
        this.p = k5bVar;
        this.a = h5bVar;
        this.b = xa7Var;
        this.c = yv1Var;
        Context q = o5b.q(yv1Var);
        h41 h41Var = new h41(q, yv1Var.Na);
        this.e = h41Var;
        h41Var.a.f(R.raw.stars_topup, 32, 32, null);
        h41Var.b.setText(d());
        l41 l41Var = new l41(yv1Var.Na, q, true, false);
        l41Var.e(ki6.M0(2131744476, null));
        l41Var.b = new k5b(this, (byte) 1);
        n5b n5bVar = new n5b(q, yv1Var.Na);
        this.f = n5bVar;
        n5bVar.b = 5000L;
        int i = aje.pj;
        wv1 wv1Var = yv1Var.Na;
        t6a t6aVar = new t6a((byte) 20);
        t6a t6aVar2 = new t6a((byte) 21);
        int P = cke.P(i, -1, 0, 0.0f, wv1Var);
        t6aVar2.b(P, n5bVar);
        wje w = cke.w(101, n5bVar);
        w.c(i, -1, 0, 0.0f, wv1Var);
        w.n = t6aVar;
        w.o = t6aVar2;
        w.m = false;
        w.g = P;
        l41Var.addView(n5bVar, nqh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        l41Var.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
        h41Var.setButton(l41Var);
        n41 b = u41.b0(yv1Var).b(h41Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = k5bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (xa7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= xa7Var.k.reactions.results.size()) {
                    break;
                }
                if (xa7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = xa7Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        o5b o5bVar = this.q;
        int i = o5bVar.a;
        nm.r(this.p);
        this.j = true;
        this.d.b();
        q3b q3bVar = this.o;
        if (q3bVar != null) {
            q3bVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        xa7 xa7Var = this.b;
        xa7Var.f(i2, c, z);
        o5bVar.g -= this.h;
        yv7.f(i).k(yv7.E3, new Object[0]);
        yv7.f(i).k(yv7.q1, Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()), xa7Var.k.reactions);
        if (o5bVar.B == this) {
            o5bVar.B = null;
        }
    }

    public final void b() {
        xa7 xa7Var;
        String str;
        int i = yv7.E3;
        nm.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            o5b o5bVar = this.q;
            o5bVar.g -= this.h;
            yv7.f(o5bVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            o5b v = o5b.v(this.q.a, false);
            gj7 w1 = gj7.w1(this.q.a);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
            long j = this.h;
            if (!v.e || v.n(null, false, false).amount >= j) {
                this.i = true;
                z2e z2eVar = new z2e();
                z2eVar.peer = w1.n1(this.a.a);
                z2eVar.msg_id = this.a.b;
                z2eVar.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                z2eVar.count = (int) this.h;
                long c = c();
                if (c == 0 || c == b6f.h(this.q.a).e()) {
                    z2eVar.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    z2eVar.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    z2eVar.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = w1.n1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(z2eVar, new xe7(this, w1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                o5b o5bVar2 = this.q;
                o5bVar2.g = 0L;
                yv7.f(o5bVar2.a).k(i, new Object[0]);
                yv7.f(this.q.a).k(yv7.q1, Long.valueOf(xa7.E0(this.b.k)), Integer.valueOf(this.b.j1()), this.b.k.reactions);
                long j2 = this.a.a;
                yv1 yv1Var = this.c;
                if (j2 >= 0) {
                    str = n6f.l(yv1Var.getMessagesController().b2(Long.valueOf(this.a.a)));
                } else {
                    tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(-this.a.a));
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
                new h7b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new l5b(this, j, b), 0L).show();
            }
        }
        this.d.b();
        q3b q3bVar = this.o;
        if (q3bVar != null && (xa7Var = this.b) != null && xa7Var.j1() == q3bVar.c) {
            this.o.c();
        }
        o5b o5bVar3 = this.q;
        if (o5bVar3.B == this) {
            o5bVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? ki6.M0(2131744482, null) : (c() == 0 || c() == b6f.h(this.q.a).e()) ? ki6.M0(2131744478, null) : ki6.a0(null, null, 2131744477, fj3.s(c()));
    }
}
