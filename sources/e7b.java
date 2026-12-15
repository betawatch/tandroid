// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class e7b {
    public final z6b a;
    public final db7 b;
    public final gw1 c;
    public final e41 d;
    public final y31 e;
    public final f7b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public j5b o;
    public final c7b p;
    public final /* synthetic */ g7b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public e7b(g7b g7bVar, z6b z6bVar, db7 db7Var, gw1 gw1Var, boolean z) {
        this.q = g7bVar;
        boolean z2 = false;
        z2 = false;
        c7b c7bVar = new c7b(this, z2 ? (byte) 1 : (byte) 0);
        this.p = c7bVar;
        this.a = z6bVar;
        this.b = db7Var;
        this.c = gw1Var;
        Context q = g7b.q(gw1Var);
        y31 y31Var = new y31(q, gw1Var.Ga);
        this.e = y31Var;
        y31Var.a.f(R.raw.stars_topup, 32, 32, null);
        y31Var.b.setText(d());
        c41 c41Var = new c41(gw1Var.Ga, q, true, false);
        c41Var.e(ki6.M0(2131744583, null));
        c41Var.b = new c7b(this, (byte) 1);
        f7b f7bVar = new f7b(q, gw1Var.Ga);
        this.f = f7bVar;
        f7bVar.b = 5000L;
        int i = gyb.pj;
        ew1 ew1Var = gw1Var.Ga;
        mja mjaVar = new mja((byte) 15);
        mja mjaVar2 = new mja((byte) 16);
        int P = izb.P(i, -1, 0, 0.0f, ew1Var);
        mjaVar2.e(P, f7bVar);
        czb w = izb.w(101, f7bVar);
        w.c(i, -1, 0, 0.0f, ew1Var);
        w.n = mjaVar;
        w.o = mjaVar2;
        w.m = false;
        w.g = P;
        c41Var.addView(f7bVar, l3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(gw1Var).b(y31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = c7bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (db7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= db7Var.k.reactions.results.size()) {
                    break;
                }
                if (db7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = db7Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        g7b g7bVar = this.q;
        int i = g7bVar.a;
        bm.r(this.p);
        this.j = true;
        this.d.b();
        j5b j5bVar = this.o;
        if (j5bVar != null) {
            j5bVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        db7 db7Var = this.b;
        db7Var.f(i2, c, z);
        g7bVar.g -= this.h;
        uv7.f(i).k(uv7.B3, new Object[0]);
        uv7.f(i).k(uv7.q1, Long.valueOf(db7.B0(db7Var.k)), Integer.valueOf(db7Var.f1()), db7Var.k.reactions);
        if (g7bVar.B == this) {
            g7bVar.B = null;
        }
    }

    public final void b() {
        db7 db7Var;
        String str;
        int i = uv7.B3;
        bm.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            g7b g7bVar = this.q;
            g7bVar.g -= this.h;
            uv7.f(g7bVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            g7b v = g7b.v(this.q.a, false);
            oj7 s1 = oj7.s1(this.q.a);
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
                if (c == 0 || c == ilc.h(this.q.a).e()) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = s1.j1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(tL_messages_sendPaidReaction, new gf7(this, s1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                g7b g7bVar2 = this.q;
                g7bVar2.g = 0L;
                uv7.f(g7bVar2.a).k(i, new Object[0]);
                uv7.f(this.q.a).k(uv7.q1, Long.valueOf(db7.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                long j2 = this.a.a;
                gw1 gw1Var = this.c;
                if (j2 >= 0) {
                    str = wlc.l(gw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                } else {
                    TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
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
                new b9b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new d7b(this, j, b), 0L).show();
            }
        }
        this.d.b();
        j5b j5bVar = this.o;
        if (j5bVar != null && (db7Var = this.b) != null && db7Var.f1() == j5bVar.c) {
            this.o.c();
        }
        g7b g7bVar3 = this.q;
        if (g7bVar3.B == this) {
            g7bVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? ki6.M0(2131744589, null) : (c() == 0 || c() == ilc.h(this.q.a).e()) ? ki6.M0(2131744585, null) : ki6.a0(null, null, 2131744584, si3.s(c()));
    }
}
