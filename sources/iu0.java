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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class iu0 {
    public static volatile iu0[] m = new iu0[4];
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

    public iu0(int i) {
        this.a = i;
    }

    public static iu0 g(int i) {
        iu0 iu0Var;
        iu0 iu0Var2 = m[i];
        if (iu0Var2 != null) {
            return iu0Var2;
        }
        synchronized (n[i]) {
            iu0Var = m[i];
            if (iu0Var == null) {
                iu0[] iu0VarArr = m;
                iu0 iu0Var3 = new iu0(i);
                iu0VarArr[i] = iu0Var3;
                iu0Var = iu0Var3;
            }
        }
        return iu0Var;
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

    public final fu0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        fu0 fu0Var = (fu0) hashMap.get(valueOf);
        if (fu0Var != null) {
            return fu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        fu0 fu0Var2 = new fu0(this.a, j);
        hashMap.put(valueOf2, fu0Var2);
        return fu0Var2;
    }

    public final gu0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        gu0 gu0Var = (gu0) hashMap.get(valueOf);
        if (gu0Var != null) {
            return gu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        gu0 gu0Var2 = new gu0(this.a, j);
        hashMap.put(valueOf2, gu0Var2);
        return gu0Var2;
    }

    public final void f(Context context, long j, long j2, qic qicVar) {
        fu0 fu0Var = (fu0) this.g.get(Long.valueOf(j));
        byte b = 0;
        if (fu0Var != null) {
            ArrayList arrayList = fu0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((TL_payments.connectedBotStarRef) arrayList.get(i)).revoked && ((TL_payments.connectedBotStarRef) arrayList.get(i)).bot_id == j2) {
                    qicVar.a((TL_payments.connectedBotStarRef) arrayList.get(i));
                    return;
                }
            }
        }
        pd pdVar = new pd(3, null, context);
        TL_payments.getConnectedStarRefBot getconnectedstarrefbot = new TL_payments.getConnectedStarRefBot();
        int i2 = this.a;
        getconnectedstarrefbot.peer = zg7.s1(i2).j1(j);
        getconnectedstarrefbot.bot = zg7.s1(i2).o1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(getconnectedstarrefbot, new du0((Object) this, (Object) pdVar, j2, (Object) qicVar, (byte) 0));
        pdVar.j0 = true;
        pdVar.setOnCancelListener(new eu0(this, sendRequest, b));
        pdVar.q(200L);
    }

    public final TLRPC.TL_payments_starsRevenueStats h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return tL_payments_starsRevenueStats;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.dark = xtb.I.o();
        int i = this.a;
        tL_payments_getStarsRevenueStats.peer = zg7.s1(i).j1(j);
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new zt0(this, j, (byte) 0));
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
        tL_payments_getStarsRevenueStats.dark = xtb.I.o();
        int i = this.a;
        tL_payments_getStarsRevenueStats.peer = zg7.s1(i).j1(j);
        TLRPC.ChatFull N0 = zg7.s1(i).N0(-j);
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new zt0(this, j, b), null, null, 0, N0 != null ? N0.stats_dc : ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        return tL_payments_starsRevenueStats;
    }

    public final hu0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        hu0 hu0Var = (hu0) hashMap.get(valueOf);
        if (hu0Var != null) {
            return hu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        hu0 hu0Var2 = new hu0();
        hashMap.put(valueOf2, hu0Var2);
        return hu0Var2;
    }

    public final void l(long j) {
        hu0 k = k(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_bots.getAdminedBots(), new cu0(this, (byte) 1));
    }

    public final void o() {
        if (this.k || this.l != null) {
            return;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new cu0(this, (byte) 0));
    }

    public final void p(int i, long j) {
        hu0 k = k(j);
        boolean[] zArr = k.d;
        if (zArr[i] || k.e[i]) {
            return;
        }
        zArr[i] = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        int i2 = this.a;
        tL_payments_getStarsTransactions.peer = zg7.s1(i2).j1(j);
        tL_payments_getStarsTransactions.inbound = i == 1;
        tL_payments_getStarsTransactions.outbound = i == 2;
        String str = k.c[i];
        tL_payments_getStarsTransactions.offset = str;
        if (str == null) {
            tL_payments_getStarsTransactions.offset = "";
        }
        ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new ng((Object) this, (Object) k, i, j, (byte) 1));
    }

    public final void q(TL_update.TL_updateStarsRevenueStatus tL_updateStarsRevenueStatus) {
        long n2 = uh3.n(tL_updateStarsRevenueStatus.peer);
        if (n2 >= 0) {
            TLRPC.TL_payments_starsRevenueStats h = h(n2, true);
            if (h != null) {
                h.status = tL_updateStarsRevenueStatus.status;
                es7.f(this.a).k(es7.D3, Long.valueOf(n2));
            }
            l(n2);
            return;
        }
        jk1 jk1Var = jk1.t1;
        if (jk1Var == null || jk1Var.p0 != uh3.n(tL_updateStarsRevenueStatus.peer)) {
            return;
        }
        jk1 jk1Var2 = jk1.t1;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = tL_updateStarsRevenueStatus.status;
        jk1Var2.M(tL_starsRevenueStatus.current_balance instanceof TL_stars.TL_starsTonAmount, tL_starsRevenueStatus);
        jk1.t1.K();
    }

    public final void r(long j) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        h(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
    }
}
