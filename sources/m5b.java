// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m5b {
    public final h5b a;
    public final ca7 b;
    public final hw1 c;
    public final e41 d;
    public final y31 e;
    public final n5b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public r3b o;
    public final k5b p;
    public final /* synthetic */ o5b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public m5b(o5b o5bVar, h5b h5bVar, ca7 ca7Var, hw1 hw1Var, boolean z) {
        this.q = o5bVar;
        boolean z2 = false;
        z2 = false;
        k5b k5bVar = new k5b(this, z2 ? (byte) 1 : (byte) 0);
        this.p = k5bVar;
        this.a = h5bVar;
        this.b = ca7Var;
        this.c = hw1Var;
        Context q = o5b.q(hw1Var);
        y31 y31Var = new y31(q, hw1Var.Ha);
        this.e = y31Var;
        y31Var.a.f(R.raw.stars_topup, 32, 32, null);
        y31Var.b.setText(d());
        c41 c41Var = new c41(hw1Var.Ha, q, true, false);
        c41Var.e(jh6.M0(2131744599, null));
        c41Var.b = new k5b(this, (byte) 1);
        n5b n5bVar = new n5b(q, hw1Var.Ha);
        this.f = n5bVar;
        n5bVar.b = 5000L;
        int i = jwb.vj;
        fw1 fw1Var = hw1Var.Ha;
        sma smaVar = new sma((byte) 13);
        sma smaVar2 = new sma((byte) 14);
        int P = hxb.P(i, -1, 0, 0.0f, fw1Var);
        smaVar2.c(P, n5bVar);
        bxb w = hxb.w(101, n5bVar);
        w.c(i, -1, 0, 0.0f, fw1Var);
        w.n = smaVar;
        w.o = smaVar2;
        w.m = false;
        w.g = P;
        c41Var.addView(n5bVar, b1f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(am.M(12.0f), am.M(8.0f), am.M(30.0f), am.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(hw1Var).b(y31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = k5bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (ca7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= ca7Var.k.reactions.results.size()) {
                    break;
                }
                if (ca7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = ca7Var.k.reactions.results.get(i2).chosen;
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
        am.r(this.p);
        this.j = true;
        this.d.b();
        r3b r3bVar = this.o;
        if (r3bVar != null) {
            r3bVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        ca7 ca7Var = this.b;
        ca7Var.f(i2, c, z);
        o5bVar.g -= this.h;
        ru7.f(i).k(ru7.B3, new Object[0]);
        ru7.f(i).k(ru7.q1, Long.valueOf(ca7.B0(ca7Var.k)), Integer.valueOf(ca7Var.f1()), ca7Var.k.reactions);
        if (o5bVar.B == this) {
            o5bVar.B = null;
        }
    }

    public final void b() {
        ca7 ca7Var;
        String str;
        int i = ru7.B3;
        am.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            o5b o5bVar = this.q;
            o5bVar.g -= this.h;
            ru7.f(o5bVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            o5b v = o5b.v(this.q.a, false);
            li7 s1 = li7.s1(this.q.a);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
            long j = this.h;
            if (!v.e || v.n(null, false, false).amount >= j) {
                this.i = true;
                TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                tL_messages_sendPaidReaction.msg_id = this.a.b;
                tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                tL_messages_sendPaidReaction.count = (int) this.h;
                tL_messages_sendPaidReaction.flags |= 1;
                long c = c();
                if (c == 0 || c == djc.h(this.q.a).e()) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = s1.j1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(tL_messages_sendPaidReaction, new de7(this, s1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                o5b o5bVar2 = this.q;
                o5bVar2.g = 0L;
                ru7.f(o5bVar2.a).k(i, new Object[0]);
                ru7.f(this.q.a).k(ru7.q1, Long.valueOf(ca7.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                long j2 = this.a.a;
                hw1 hw1Var = this.c;
                if (j2 >= 0) {
                    str = rjc.l(hw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                } else {
                    TLRPC.Chat M0 = hw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
                    str = M0 == null ? "" : M0.title;
                }
                String str2 = str;
                Context parentActivity = this.c.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.I1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                new i7b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new l5b(this, j, b), 0L).show();
            }
        }
        this.d.b();
        r3b r3bVar = this.o;
        if (r3bVar != null && (ca7Var = this.b) != null && ca7Var.f1() == r3bVar.c) {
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
        return c() == 2666000 ? jh6.M0(2131744605, null) : (c() == 0 || c() == djc.h(this.q.a).e()) ? jh6.M0(2131744601, null) : jh6.a0(null, null, 2131744600, fi3.s(c()));
    }
}
