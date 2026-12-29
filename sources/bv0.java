// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bv0 {
    public static volatile bv0[] m = new bv0[4];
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

    public bv0(int i) {
        this.a = i;
    }

    public static bv0 g(int i) {
        bv0 bv0Var;
        bv0 bv0Var2 = m[i];
        if (bv0Var2 != null) {
            return bv0Var2;
        }
        synchronized (n[i]) {
            bv0Var = m[i];
            if (bv0Var == null) {
                bv0[] bv0VarArr = m;
                bv0 bv0Var3 = new bv0(i);
                bv0VarArr[i] = bv0Var3;
                bv0Var = bv0Var3;
            }
        }
        return bv0Var;
    }

    public final boolean a(long j) {
        htc htcVar;
        yid h = h(j, false);
        return (h == null || (htcVar = h.status) == null || (htcVar.available_balance.amount <= 0 && htcVar.overall_revenue.amount <= 0 && htcVar.current_balance.amount <= 0)) ? false : true;
    }

    public final boolean b(long j) {
        htc htcVar;
        yid j2 = j(j, false);
        return (j2 == null || (htcVar = j2.status) == null || (htcVar.current_balance.amount <= 0 && htcVar.available_balance.amount <= 0 && htcVar.overall_revenue.amount <= 0)) ? false : true;
    }

    public final TL_stars.StarsAmount c(long j) {
        yid h = h(j, false);
        return h == null ? TL_stars.StarsAmount.ofStars(0L) : h.status.current_balance;
    }

    public final yu0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        yu0 yu0Var = (yu0) hashMap.get(valueOf);
        if (yu0Var != null) {
            return yu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        yu0 yu0Var2 = new yu0(this.a, j);
        hashMap.put(valueOf2, yu0Var2);
        return yu0Var2;
    }

    public final zu0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        zu0 zu0Var = (zu0) hashMap.get(valueOf);
        if (zu0Var != null) {
            return zu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        zu0 zu0Var2 = new zu0(this.a, j);
        hashMap.put(valueOf2, zu0Var2);
        return zu0Var2;
    }

    public final void f(Context context, long j, long j2, ubf ubfVar) {
        yu0 yu0Var = (yu0) this.g.get(Long.valueOf(j));
        byte b = 0;
        if (yu0Var != null) {
            ArrayList arrayList = yu0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((yzb) arrayList.get(i)).revoked && ((yzb) arrayList.get(i)).bot_id == j2) {
                    ubfVar.a((yzb) arrayList.get(i));
                    return;
                }
            }
        }
        ze zeVar = new ze(3, null, context);
        i8e i8eVar = new i8e();
        int i2 = this.a;
        i8eVar.peer = mk7.w1(i2).n1(j);
        i8eVar.bot = mk7.w1(i2).s1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(i8eVar, new wu0((Object) this, (Object) zeVar, j2, (Object) ubfVar, (byte) 0));
        zeVar.m0 = true;
        zeVar.setOnCancelListener(new xu0(this, sendRequest, b));
        zeVar.r(200L);
    }

    public final yid h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        yid yidVar = (yid) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return yidVar;
        }
        f9e f9eVar = new f9e();
        f9eVar.dark = yle.I.o();
        int i = this.a;
        f9eVar.peer = mk7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(f9eVar, new su0(this, j, (byte) 1));
        return yidVar;
    }

    public final long i(long j) {
        htc htcVar;
        TL_stars.StarsAmount starsAmount;
        yid j2 = j(j, false);
        if (j2 == null || (htcVar = j2.status) == null || (starsAmount = htcVar.current_balance) == null) {
            return 0L;
        }
        return starsAmount.amount;
    }

    public final yid j(long j, boolean z) {
        Long l = (Long) this.d.get(Long.valueOf(j));
        yid yidVar = (yid) this.e.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return yidVar;
        }
        f9e f9eVar = new f9e();
        f9eVar.ton = true;
        f9eVar.dark = yle.I.o();
        int i = this.a;
        f9eVar.peer = mk7.w1(i).n1(j);
        dxb P0 = mk7.w1(i).P0(-j);
        ConnectionsManager.getInstance(i).sendRequest(f9eVar, new su0(this, j, (byte) 0), null, null, 0, P0 != null ? P0.stats_dc : ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        return yidVar;
    }

    public final av0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        av0 av0Var = (av0) hashMap.get(valueOf);
        if (av0Var != null) {
            return av0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        av0 av0Var2 = new av0();
        hashMap.put(valueOf2, av0Var2);
        return av0Var2;
    }

    public final void l(long j) {
        av0 k = k(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(new fsd(), new vu0(this, (byte) 1));
    }

    public final void o() {
        if (this.k || this.l != null) {
            return;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new ntd(), new vu0(this, (byte) 0));
    }

    public final void p(int i, long j) {
        av0 k = k(j);
        boolean[] zArr = k.d;
        if (zArr[i] || k.e[i]) {
            return;
        }
        zArr[i] = true;
        k9e k9eVar = new k9e();
        int i2 = this.a;
        k9eVar.peer = mk7.w1(i2).n1(j);
        k9eVar.inbound = i == 1;
        k9eVar.outbound = i == 2;
        String str = k.c[i];
        k9eVar.offset = str;
        if (str == null) {
            k9eVar.offset = "";
        }
        k9eVar.limit = 50;
        ConnectionsManager.getInstance(i2).sendRequest(k9eVar, new yh((Object) this, (Object) k, i, j, (byte) 1));
    }

    public final void q(a1d a1dVar) {
        long n2 = gj3.n(a1dVar.peer);
        if (n2 >= 0) {
            yid h = h(n2, true);
            if (h != null) {
                h.status = a1dVar.status;
                ex7.f(this.a).k(ex7.I3, Long.valueOf(n2));
            }
            l(n2);
            return;
        }
        zk1 zk1Var = zk1.w1;
        if (zk1Var == null || zk1Var.s0 != gj3.n(a1dVar.peer)) {
            return;
        }
        zk1 zk1Var2 = zk1.w1;
        htc htcVar = a1dVar.status;
        zk1Var2.M(htcVar.current_balance instanceof TL_stars.TL_starsTonAmount, htcVar);
        zk1.w1.K();
    }

    public final void r(long j) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        h(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
    }
}
