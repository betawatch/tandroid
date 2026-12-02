// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class h2b {
    public final c2b a;
    public final z77 b;
    public final ov1 c;
    public final h31 d;
    public final b31 e;
    public final i2b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public l0b o;
    public final f2b p;
    public final /* synthetic */ j2b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public h2b(j2b j2bVar, c2b c2bVar, z77 z77Var, ov1 ov1Var, boolean z) {
        this.q = j2bVar;
        boolean z2 = false;
        z2 = false;
        f2b f2bVar = new f2b(this, z2 ? (byte) 1 : (byte) 0);
        this.p = f2bVar;
        this.a = c2bVar;
        this.b = z77Var;
        this.c = ov1Var;
        Context q = j2b.q(ov1Var);
        b31 b31Var = new b31(q, ov1Var.Da);
        this.e = b31Var;
        b31Var.a.f(R.raw.stars_topup, 32, 32, null);
        b31Var.b.setText(d());
        f31 f31Var = new f31(ov1Var.Da, q, true, false);
        f31Var.e(ue6.M0(2131744667, null));
        f31Var.b = new f2b(this, (byte) 1);
        i2b i2bVar = new i2b(q, ov1Var.Da);
        this.f = i2bVar;
        i2bVar.b = 5000L;
        int i = etb.xj;
        mv1 mv1Var = ov1Var.Da;
        wka wkaVar = new wka((byte) 9);
        wka wkaVar2 = new wka((byte) 10);
        int P = cub.P(i, -1, 0, 0.0f, mv1Var);
        wkaVar2.a(P, i2bVar);
        wtb w = cub.w(101, i2bVar);
        w.c(i, -1, 0, 0.0f, mv1Var);
        w.n = wkaVar;
        w.o = wkaVar2;
        w.m = false;
        w.g = P;
        f31Var.addView(i2bVar, vxe.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        f31Var.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
        b31Var.setButton(f31Var);
        h31 b = p31.b0(ov1Var).b(b31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = f2bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (z77Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= z77Var.k.reactions.results.size()) {
                    break;
                }
                if (z77Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = z77Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        j2b j2bVar = this.q;
        int i = j2bVar.a;
        gl.r(this.p);
        this.j = true;
        this.d.b();
        l0b l0bVar = this.o;
        if (l0bVar != null) {
            l0bVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        z77 z77Var = this.b;
        z77Var.f(i2, c, z);
        j2bVar.g -= this.h;
        or7.f(i).k(or7.z3, new Object[0]);
        or7.f(i).k(or7.o1, Long.valueOf(z77.B0(z77Var.k)), Integer.valueOf(z77Var.e1()), z77Var.k.reactions);
        if (j2bVar.B == this) {
            j2bVar.B = null;
        }
    }

    public final void b() {
        z77 z77Var;
        String str;
        int i = or7.z3;
        gl.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            j2b j2bVar = this.q;
            j2bVar.g -= this.h;
            or7.f(j2bVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            j2b v = j2b.v(this.q.a, false);
            fg7 s1 = fg7.s1(this.q.a);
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
                if (c == 0 || c == dgc.h(this.q.a).e()) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = s1.j1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(tL_messages_sendPaidReaction, new zb7(this, s1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                j2b j2bVar2 = this.q;
                j2bVar2.g = 0L;
                or7.f(j2bVar2.a).k(i, new Object[0]);
                or7.f(this.q.a).k(or7.o1, Long.valueOf(z77.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                long j2 = this.a.a;
                ov1 ov1Var = this.c;
                if (j2 >= 0) {
                    str = rgc.l(ov1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                } else {
                    TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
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
                new c4b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new g2b(this, j, b), 0L).show();
            }
        }
        this.d.b();
        l0b l0bVar = this.o;
        if (l0bVar != null && (z77Var = this.b) != null && z77Var.e1() == l0bVar.c) {
            this.o.c();
        }
        j2b j2bVar3 = this.q;
        if (j2bVar3.B == this) {
            j2bVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? ue6.M0(2131744673, null) : (c() == 0 || c() == dgc.h(this.q.a).e()) ? ue6.M0(2131744669, null) : ue6.a0(null, null, 2131744668, bh3.s(c()));
    }
}
