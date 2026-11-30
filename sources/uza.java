// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uza {
    public final pza a;
    public final y57 b;
    public final cv1 c;
    public final w21 d;
    public final q21 e;
    public final vza f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public zxa o;
    public final sza p;
    public final /* synthetic */ wza q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public uza(wza wzaVar, pza pzaVar, y57 y57Var, cv1 cv1Var, boolean z) {
        this.q = wzaVar;
        boolean z2 = false;
        z2 = false;
        sza szaVar = new sza(this, z2 ? (byte) 1 : (byte) 0);
        this.p = szaVar;
        this.a = pzaVar;
        this.b = y57Var;
        this.c = cv1Var;
        Context q = wza.q(cv1Var);
        q21 q21Var = new q21(q, cv1Var.Ca);
        this.e = q21Var;
        q21Var.a.f(R.raw.stars_topup, 32, 32, null);
        q21Var.b.setText(d());
        u21 u21Var = new u21(cv1Var.Ca, q, true, false);
        u21Var.e(sc6.M0(2131744672, null));
        u21Var.b = new sza(this, (byte) 1);
        vza vzaVar = new vza(q, cv1Var.Ca);
        this.f = vzaVar;
        vzaVar.b = 5000L;
        int i = pqb.xj;
        av1 av1Var = cv1Var.Ca;
        eu9 eu9Var = new eu9((byte) 28);
        eu9 eu9Var2 = new eu9((byte) 29);
        int P = nrb.P(i, -1, 0, 0.0f, av1Var);
        eu9Var2.d(P, vzaVar);
        hrb w = nrb.w(101, vzaVar);
        w.c(i, -1, 0, 0.0f, av1Var);
        w.n = eu9Var;
        w.o = eu9Var2;
        w.m = false;
        w.g = P;
        u21Var.addView(vzaVar, que.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u21Var.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
        q21Var.setButton(u21Var);
        w21 b = e31.b0(cv1Var).b(q21Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = szaVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (y57Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= y57Var.k.reactions.results.size()) {
                    break;
                }
                if (y57Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = y57Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        wza wzaVar = this.q;
        int i = wzaVar.a;
        gl.r(this.p);
        this.j = true;
        this.d.b();
        zxa zxaVar = this.o;
        if (zxaVar != null) {
            zxaVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        y57 y57Var = this.b;
        y57Var.f(i2, c, z);
        wzaVar.g -= this.h;
        ep7.f(i).k(ep7.A3, new Object[0]);
        ep7.f(i).k(ep7.o1, Long.valueOf(y57.B0(y57Var.k)), Integer.valueOf(y57Var.e1()), y57Var.k.reactions);
        if (wzaVar.B == this) {
            wzaVar.B = null;
        }
    }

    public final void b() {
        y57 y57Var;
        String str;
        int i = ep7.A3;
        gl.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            wza wzaVar = this.q;
            wzaVar.g -= this.h;
            ep7.f(wzaVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            wza v = wza.v(this.q.a, false);
            ce7 s1 = ce7.s1(this.q.a);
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
                if (c == 0 || c == pdc.h(this.q.a).e()) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = s1.j1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(tL_messages_sendPaidReaction, new w97(this, s1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                wza wzaVar2 = this.q;
                wzaVar2.g = 0L;
                ep7.f(wzaVar2.a).k(i, new Object[0]);
                ep7.f(this.q.a).k(ep7.o1, Long.valueOf(y57.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                long j2 = this.a.a;
                cv1 cv1Var = this.c;
                if (j2 >= 0) {
                    str = cec.l(cv1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                } else {
                    TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
                    str = M0 == null ? "" : M0.title;
                }
                String str2 = str;
                Context parentActivity = this.c.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                new r1b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new tza(this, j, b), 0L).show();
            }
        }
        this.d.b();
        zxa zxaVar = this.o;
        if (zxaVar != null && (y57Var = this.b) != null && y57Var.e1() == zxaVar.c) {
            this.o.c();
        }
        wza wzaVar3 = this.q;
        if (wzaVar3.B == this) {
            wzaVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? sc6.M0(2131744678, null) : (c() == 0 || c() == pdc.h(this.q.a).e()) ? sc6.M0(2131744674, null) : sc6.a0(null, null, 2131744673, fg3.s(c()));
    }
}
