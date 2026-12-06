// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ou0 {
    public static volatile ou0[] m = new ou0[4];
    public static final Object[] n = new Object[4];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public final HashMap h = new HashMap();
    public boolean i;
    public ArrayList j;
    public boolean k;
    public ArrayList l;

    static {
        for (int i = 0; i < 4; i++) {
            n[i] = new Object();
        }
    }

    public ou0(int i) {
        this.a = i;
    }

    public static ou0 g(int i) {
        ou0 ou0Var;
        ou0 ou0Var2 = m[i];
        if (ou0Var2 != null) {
            return ou0Var2;
        }
        synchronized (n[i]) {
            ou0Var = m[i];
            if (ou0Var == null) {
                ou0[] ou0VarArr = m;
                ou0 ou0Var3 = new ou0(i);
                ou0VarArr[i] = ou0Var3;
                ou0Var = ou0Var3;
            }
        }
        return ou0Var;
    }

    public final boolean a(long j) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        TLRPC.TL_payments_starsRevenueStats h = h(j, false);
        return (h == null || (tL_starsRevenueStatus = h.status) == null || (tL_starsRevenueStatus.available_balance.amount <= 0 && tL_starsRevenueStatus.overall_revenue.amount <= 0 && tL_starsRevenueStatus.current_balance.amount <= 0)) ? false : true;
    }

    public final boolean b(long j) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        TLRPC.TL_payments_starsRevenueStats j2 = j(j, false);
        return (j2 == null || (tL_starsRevenueStatus = j2.status) == null || (tL_starsRevenueStatus.current_balance.amount <= 0 && tL_starsRevenueStatus.available_balance.amount <= 0 && tL_starsRevenueStatus.overall_revenue.amount <= 0)) ? false : true;
    }

    public final TL_stars.StarsAmount c(long j) {
        TLRPC.TL_payments_starsRevenueStats h = h(j, false);
        return h == null ? TL_stars.StarsAmount.ofStars(0L) : h.status.current_balance;
    }

    public final lu0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        lu0 lu0Var = (lu0) hashMap.get(valueOf);
        if (lu0Var != null) {
            return lu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        lu0 lu0Var2 = new lu0(this.a, j);
        hashMap.put(valueOf2, lu0Var2);
        return lu0Var2;
    }

    public final mu0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        mu0 mu0Var = (mu0) hashMap.get(valueOf);
        if (mu0Var != null) {
            return mu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        mu0 mu0Var2 = new mu0(this.a, j);
        hashMap.put(valueOf2, mu0Var2);
        return mu0Var2;
    }

    public final void f(Context context, long j, long j2, mkc mkcVar) {
        lu0 lu0Var = (lu0) this.g.get(Long.valueOf(j));
        byte b = 0;
        if (lu0Var != null) {
            ArrayList arrayList = lu0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((TL_payments.connectedBotStarRef) arrayList.get(i)).revoked && ((TL_payments.connectedBotStarRef) arrayList.get(i)).bot_id == j2) {
                    mkcVar.a((TL_payments.connectedBotStarRef) arrayList.get(i));
                    return;
                }
            }
        }
        wd wdVar = new wd(3, null, context);
        TL_payments.getConnectedStarRefBot getconnectedstarrefbot = new TL_payments.getConnectedStarRefBot();
        int i2 = this.a;
        getconnectedstarrefbot.peer = qh7.s1(i2).j1(j);
        getconnectedstarrefbot.bot = qh7.s1(i2).o1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(getconnectedstarrefbot, new ju0((Object) this, (Object) wdVar, j2, (Object) mkcVar, (byte) 0));
        wdVar.j0 = true;
        wdVar.setOnCancelListener(new ku0(this, sendRequest, b));
        wdVar.t(200L);
    }

    public final TLRPC.TL_payments_starsRevenueStats h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return tL_payments_starsRevenueStats;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.dark = svb.I.o();
        int i = this.a;
        tL_payments_getStarsRevenueStats.peer = qh7.s1(i).j1(j);
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new fu0(this, j, (byte) 0));
        return tL_payments_starsRevenueStats;
    }

    public final long i(long j) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        TL_stars.StarsAmount starsAmount;
        TLRPC.TL_payments_starsRevenueStats j2 = j(j, false);
        if (j2 == null || (tL_starsRevenueStatus = j2.status) == null || (starsAmount = tL_starsRevenueStatus.current_balance) == null) {
            return 0L;
        }
        return starsAmount.amount;
    }

    public final TLRPC.TL_payments_starsRevenueStats j(long j, boolean z) {
        Long l = (Long) this.d.get(Long.valueOf(j));
        TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) this.e.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return tL_payments_starsRevenueStats;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        byte b = 1;
        tL_payments_getStarsRevenueStats.ton = true;
        tL_payments_getStarsRevenueStats.dark = svb.I.o();
        int i = this.a;
        tL_payments_getStarsRevenueStats.peer = qh7.s1(i).j1(j);
        TLRPC.ChatFull N0 = qh7.s1(i).N0(-j);
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new fu0(this, j, b), null, null, 0, N0 != null ? N0.stats_dc : ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        return tL_payments_starsRevenueStats;
    }

    public final nu0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        nu0 nu0Var = (nu0) hashMap.get(valueOf);
        if (nu0Var != null) {
            return nu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        nu0 nu0Var2 = new nu0();
        hashMap.put(valueOf2, nu0Var2);
        return nu0Var2;
    }

    public final void l(long j) {
        nu0 k = k(j);
        boolean[] zArr = k.d;
        for (int i = 0; i < 3; i++) {
            if (!zArr[i]) {
                k.a[i].clear();
                k.c[i] = null;
                zArr[i] = false;
                k.e[i] = false;
                p(i, j);
            }
        }
    }

    public final boolean m(long j) {
        return j(j, false) != null;
    }

    public final void n() {
        if (this.i || this.j != null) {
            return;
        }
        this.i = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_bots.getAdminedBots(), new iu0(this, (byte) 1));
    }

    public final void o() {
        if (this.k || this.l != null) {
            return;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new iu0(this, (byte) 0));
    }

    public final void p(int i, long j) {
        nu0 k = k(j);
        boolean[] zArr = k.d;
        if (zArr[i] || k.e[i]) {
            return;
        }
        zArr[i] = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        int i2 = this.a;
        tL_payments_getStarsTransactions.peer = qh7.s1(i2).j1(j);
        tL_payments_getStarsTransactions.inbound = i == 1;
        tL_payments_getStarsTransactions.outbound = i == 2;
        String str = k.c[i];
        tL_payments_getStarsTransactions.offset = str;
        if (str == null) {
            tL_payments_getStarsTransactions.offset = "";
        }
        ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new ug((Object) this, (Object) k, i, j, (byte) 1));
    }

    public final void q(TL_update.TL_updateStarsRevenueStatus tL_updateStarsRevenueStatus) {
        long n2 = ai3.n(tL_updateStarsRevenueStatus.peer);
        if (n2 >= 0) {
            TLRPC.TL_payments_starsRevenueStats h = h(n2, true);
            if (h != null) {
                h.status = tL_updateStarsRevenueStatus.status;
                yt7.f(this.a).k(yt7.F3, Long.valueOf(n2));
            }
            l(n2);
            return;
        }
        pk1 pk1Var = pk1.t1;
        if (pk1Var == null || pk1Var.p0 != ai3.n(tL_updateStarsRevenueStatus.peer)) {
            return;
        }
        pk1 pk1Var2 = pk1.t1;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = tL_updateStarsRevenueStatus.status;
        pk1Var2.M(tL_starsRevenueStatus.current_balance instanceof TL_stars.TL_starsTonAmount, tL_starsRevenueStatus);
        pk1.t1.K();
    }

    public final void r(long j) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        h(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
    }
}
