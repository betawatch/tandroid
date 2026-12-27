// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bw0 {
    public static volatile bw0[] m = new bw0[4];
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

    public bw0(int i) {
        this.a = i;
    }

    public static bw0 g(int i) {
        bw0 bw0Var;
        bw0 bw0Var2 = m[i];
        if (bw0Var2 != null) {
            return bw0Var2;
        }
        synchronized (n[i]) {
            bw0Var = m[i];
            if (bw0Var == null) {
                bw0[] bw0VarArr = m;
                bw0 bw0Var3 = new bw0(i);
                bw0VarArr[i] = bw0Var3;
                bw0Var = bw0Var3;
            }
        }
        return bw0Var;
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

    public final yv0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        yv0 yv0Var = (yv0) hashMap.get(valueOf);
        if (yv0Var != null) {
            return yv0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        yv0 yv0Var2 = new yv0(this.a, j);
        hashMap.put(valueOf2, yv0Var2);
        return yv0Var2;
    }

    public final zv0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        zv0 zv0Var = (zv0) hashMap.get(valueOf);
        if (zv0Var != null) {
            return zv0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        zv0 zv0Var2 = new zv0(this.a, j);
        hashMap.put(valueOf2, zv0Var2);
        return zv0Var2;
    }

    public final void f(Context context, long j, long j2, qhe qheVar) {
        yv0 yv0Var = (yv0) this.g.get(Long.valueOf(j));
        byte b = 0;
        if (yv0Var != null) {
            ArrayList arrayList = yv0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((j2c) arrayList.get(i)).revoked && ((j2c) arrayList.get(i)).bot_id == j2) {
                    qheVar.a((j2c) arrayList.get(i));
                    return;
                }
            }
        }
        df dfVar = new df(3, null, context);
        ndd nddVar = new ndd();
        int i2 = this.a;
        nddVar.peer = kq7.w1(i2).n1(j);
        nddVar.bot = kq7.w1(i2).s1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(nddVar, new wv0((Object) this, (Object) dfVar, j2, (Object) qheVar, (byte) 0));
        dfVar.m0 = true;
        dfVar.setOnCancelListener(new xv0(this, sendRequest, b));
        dfVar.r(200L);
    }

    public final TLRPC.TL_payments_starsRevenueStats h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return tL_payments_starsRevenueStats;
        }
        ked kedVar = new ked();
        kedVar.dark = ord.I.o();
        int i = this.a;
        kedVar.peer = kq7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(kedVar, new sv0(this, j, (byte) 0));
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
        ked kedVar = new ked();
        byte b = 1;
        kedVar.ton = true;
        kedVar.dark = ord.I.o();
        int i = this.a;
        kedVar.peer = kq7.w1(i).n1(j);
        TLRPC.ChatFull P0 = kq7.w1(i).P0(-j);
        ConnectionsManager.getInstance(i).sendRequest(kedVar, new sv0(this, j, b), null, null, 0, P0 != null ? P0.stats_dc : ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        return tL_payments_starsRevenueStats;
    }

    public final aw0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        aw0 aw0Var = (aw0) hashMap.get(valueOf);
        if (aw0Var != null) {
            return aw0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        aw0 aw0Var2 = new aw0();
        hashMap.put(valueOf2, aw0Var2);
        return aw0Var2;
    }

    public final void l(long j) {
        aw0 k = k(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(new hxc(), new vv0(this, (byte) 1));
    }

    public final void o() {
        if (this.k || this.l != null) {
            return;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new pyc(), new vv0(this, (byte) 0));
    }

    public final void p(int i, long j) {
        aw0 k = k(j);
        boolean[] zArr = k.d;
        if (zArr[i] || k.e[i]) {
            return;
        }
        zArr[i] = true;
        ped pedVar = new ped();
        int i2 = this.a;
        pedVar.peer = kq7.w1(i2).n1(j);
        pedVar.inbound = i == 1;
        pedVar.outbound = i == 2;
        String str = k.c[i];
        pedVar.offset = str;
        if (str == null) {
            pedVar.offset = "";
        }
        pedVar.limit = 50;
        ConnectionsManager.getInstance(i2).sendRequest(pedVar, new ai((Object) this, (Object) k, i, j, (byte) 1));
    }

    public final void q(ffc ffcVar) {
        long n2 = dm3.n(ffcVar.peer);
        if (n2 >= 0) {
            TLRPC.TL_payments_starsRevenueStats h = h(n2, true);
            if (h != null) {
                h.status = ffcVar.status;
                e38.f(this.a).k(e38.I3, Long.valueOf(n2));
            }
            l(n2);
            return;
        }
        jm1 jm1Var = jm1.w1;
        if (jm1Var == null || jm1Var.s0 != dm3.n(ffcVar.peer)) {
            return;
        }
        jm1 jm1Var2 = jm1.w1;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = ffcVar.status;
        jm1Var2.M(tL_starsRevenueStatus.current_balance instanceof TL_stars.TL_starsTonAmount, tL_starsRevenueStatus);
        jm1.w1.K();
    }

    public final void r(long j) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        h(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
    }
}
