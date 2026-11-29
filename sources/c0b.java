// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c0b {
    public final xza a;
    public final s67 b;
    public final zv1 c;
    public final v31 d;
    public final p31 e;
    public final d0b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public gya o;
    public final a0b p;
    public final /* synthetic */ e0b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public c0b(e0b e0bVar, xza xzaVar, s67 s67Var, zv1 zv1Var, boolean z) {
        this.q = e0bVar;
        boolean z2 = false;
        z2 = false;
        a0b a0bVar = new a0b(this, z2 ? (byte) 1 : (byte) 0);
        this.p = a0bVar;
        this.a = xzaVar;
        this.b = s67Var;
        this.c = zv1Var;
        Context q = e0b.q(zv1Var);
        p31 p31Var = new p31(q, zv1Var.Ca);
        this.e = p31Var;
        p31Var.a.f(R.raw.stars_topup, 32, 32, null);
        p31Var.b.setText(d());
        t31 t31Var = new t31(zv1Var.Ca, q, true, false);
        t31Var.e(nd6.M0(2131744648, null));
        t31Var.b = new a0b(this, (byte) 1);
        d0b d0bVar = new d0b(q, zv1Var.Ca);
        this.f = d0bVar;
        d0bVar.b = 5000L;
        int i = brb.xj;
        xv1 xv1Var = zv1Var.Ca;
        vpa vpaVar = new vpa((byte) 4);
        vpa vpaVar2 = new vpa((byte) 5);
        int P = asb.P(i, -1, 0, 0.0f, xv1Var);
        vpaVar2.a(P, d0bVar);
        urb w = asb.w(101, d0bVar);
        w.c(i, -1, 0, 0.0f, xv1Var);
        w.n = vpaVar;
        w.o = vpaVar2;
        w.m = false;
        w.g = P;
        t31Var.addView(d0bVar, dve.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        t31Var.e.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(30.0f), hm.L(8.0f));
        p31Var.setButton(t31Var);
        v31 b = d41.b0(zv1Var).b(p31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = a0bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (s67Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= s67Var.k.reactions.results.size()) {
                    break;
                }
                if (s67Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = s67Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        e0b e0bVar = this.q;
        int i = e0bVar.a;
        hm.r(this.p);
        this.j = true;
        this.d.b();
        gya gyaVar = this.o;
        if (gyaVar != null) {
            gyaVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        s67 s67Var = this.b;
        s67Var.f(i2, c, z);
        e0bVar.g -= this.h;
        op7.f(i).k(op7.z3, new Object[0]);
        op7.f(i).k(op7.o1, Long.valueOf(s67.B0(s67Var.k)), Integer.valueOf(s67Var.e1()), s67Var.k.reactions);
        if (e0bVar.B == this) {
            e0bVar.B = null;
        }
    }

    public final void b() {
        s67 s67Var;
        String str;
        int i = op7.z3;
        hm.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            e0b e0bVar = this.q;
            e0bVar.g -= this.h;
            op7.f(e0bVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            e0b v = e0b.v(this.q.a, false);
            ye7 t1 = ye7.t1(this.q.a);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
            long j = this.h;
            if (!v.e || v.n(null, false, false).amount >= j) {
                this.i = true;
                TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                tL_messages_sendPaidReaction.peer = t1.k1(this.a.a);
                tL_messages_sendPaidReaction.msg_id = this.a.b;
                tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                tL_messages_sendPaidReaction.count = (int) this.h;
                tL_messages_sendPaidReaction.flags |= 1;
                long c = c();
                if (c == 0 || c == aec.h(this.q.a).e()) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = t1.k1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(tL_messages_sendPaidReaction, new ta7(this, t1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                e0b e0bVar2 = this.q;
                e0bVar2.g = 0L;
                op7.f(e0bVar2.a).k(i, new Object[0]);
                op7.f(this.q.a).k(op7.o1, Long.valueOf(s67.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                long j2 = this.a.a;
                zv1 zv1Var = this.c;
                if (j2 >= 0) {
                    str = nec.l(zv1Var.getMessagesController().Y1(Long.valueOf(this.a.a)));
                } else {
                    TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-this.a.a));
                    str = N0 == null ? "" : N0.title;
                }
                String str2 = str;
                Context parentActivity = this.c.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                new x1b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new b0b(this, j, b), 0L).show();
            }
        }
        this.d.b();
        gya gyaVar = this.o;
        if (gyaVar != null && (s67Var = this.b) != null && s67Var.e1() == gyaVar.c) {
            this.o.c();
        }
        e0b e0bVar3 = this.q;
        if (e0bVar3.B == this) {
            e0bVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? nd6.M0(2131744654, null) : (c() == 0 || c() == aec.h(this.q.a).e()) ? nd6.M0(2131744650, null) : nd6.a0(null, null, 2131744649, fh3.s(c()));
    }
}
