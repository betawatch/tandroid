// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        pqc pqcVar;
        egd h = h(j, false);
        return (h == null || (pqcVar = h.status) == null || (pqcVar.available_balance.amount <= 0 && pqcVar.overall_revenue.amount <= 0 && pqcVar.current_balance.amount <= 0)) ? false : true;
    }

    public final boolean b(long j) {
        pqc pqcVar;
        egd j2 = j(j, false);
        return (j2 == null || (pqcVar = j2.status) == null || (pqcVar.current_balance.amount <= 0 && pqcVar.available_balance.amount <= 0 && pqcVar.overall_revenue.amount <= 0)) ? false : true;
    }

    public final TL_stars.StarsAmount c(long j) {
        egd h = h(j, false);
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

    public final void f(Context context, long j, long j2, d8f d8fVar) {
        yu0 yu0Var = (yu0) this.g.get(Long.valueOf(j));
        byte b = 0;
        if (yu0Var != null) {
            ArrayList arrayList = yu0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((qxb) arrayList.get(i)).revoked && ((qxb) arrayList.get(i)).bot_id == j2) {
                    d8fVar.a((qxb) arrayList.get(i));
                    return;
                }
            }
        }
        ze zeVar = new ze(3, null, context);
        l5e l5eVar = new l5e();
        int i2 = this.a;
        l5eVar.peer = gj7.w1(i2).n1(j);
        l5eVar.bot = gj7.w1(i2).s1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(l5eVar, new wu0((Object) this, (Object) zeVar, j2, (Object) d8fVar, (byte) 0));
        zeVar.m0 = true;
        zeVar.setOnCancelListener(new xu0(this, sendRequest, b));
        zeVar.r(200L);
    }

    public final egd h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        egd egdVar = (egd) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return egdVar;
        }
        i6e i6eVar = new i6e();
        i6eVar.dark = aje.I.o();
        int i = this.a;
        i6eVar.peer = gj7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(i6eVar, new su0(this, j, (byte) 1));
        return egdVar;
    }

    public final long i(long j) {
        pqc pqcVar;
        TL_stars.StarsAmount starsAmount;
        egd j2 = j(j, false);
        if (j2 == null || (pqcVar = j2.status) == null || (starsAmount = pqcVar.current_balance) == null) {
            return 0L;
        }
        return starsAmount.amount;
    }

    public final egd j(long j, boolean z) {
        Long l = (Long) this.d.get(Long.valueOf(j));
        egd egdVar = (egd) this.e.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return egdVar;
        }
        i6e i6eVar = new i6e();
        i6eVar.ton = true;
        i6eVar.dark = aje.I.o();
        int i = this.a;
        i6eVar.peer = gj7.w1(i).n1(j);
        vub P0 = gj7.w1(i).P0(-j);
        ConnectionsManager.getInstance(i).sendRequest(i6eVar, new su0(this, j, (byte) 0), null, null, 0, P0 != null ? P0.stats_dc : ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        return egdVar;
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
        ConnectionsManager.getInstance(this.a).sendRequest(new kpd(), new vu0(this, (byte) 1));
    }

    public final void o() {
        if (this.k || this.l != null) {
            return;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new sqd(), new vu0(this, (byte) 0));
    }

    public final void p(int i, long j) {
        av0 k = k(j);
        boolean[] zArr = k.d;
        if (zArr[i] || k.e[i]) {
            return;
        }
        zArr[i] = true;
        n6e n6eVar = new n6e();
        int i2 = this.a;
        n6eVar.peer = gj7.w1(i2).n1(j);
        n6eVar.inbound = i == 1;
        n6eVar.outbound = i == 2;
        String str = k.c[i];
        n6eVar.offset = str;
        if (str == null) {
            n6eVar.offset = "";
        }
        n6eVar.limit = 50;
        ConnectionsManager.getInstance(i2).sendRequest(n6eVar, new yh((Object) this, (Object) k, i, j, (byte) 1));
    }

    public final void q(hyc hycVar) {
        long n2 = fj3.n(hycVar.peer);
        if (n2 >= 0) {
            egd h = h(n2, true);
            if (h != null) {
                h.status = hycVar.status;
                yv7.f(this.a).k(yv7.I3, Long.valueOf(n2));
            }
            l(n2);
            return;
        }
        yk1 yk1Var = yk1.w1;
        if (yk1Var == null || yk1Var.s0 != fj3.n(hycVar.peer)) {
            return;
        }
        yk1 yk1Var2 = yk1.w1;
        pqc pqcVar = hycVar.status;
        yk1Var2.M(pqcVar.current_balance instanceof TL_stars.TL_starsTonAmount, pqcVar);
        yk1.w1.K();
    }

    public final void r(long j) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        h(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
    }
}
