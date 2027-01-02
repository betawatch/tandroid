// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nu0 {
    public static volatile nu0[] m = new nu0[4];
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

    public nu0(int i) {
        this.a = i;
    }

    public static nu0 g(int i) {
        nu0 nu0Var;
        nu0 nu0Var2 = m[i];
        if (nu0Var2 != null) {
            return nu0Var2;
        }
        synchronized (n[i]) {
            nu0Var = m[i];
            if (nu0Var == null) {
                nu0[] nu0VarArr = m;
                nu0 nu0Var3 = new nu0(i);
                nu0VarArr[i] = nu0Var3;
                nu0Var = nu0Var3;
            }
        }
        return nu0Var;
    }

    public final boolean a(long j) {
        hyc hycVar;
        wrd h = h(j, false);
        return (h == null || (hycVar = h.status) == null || (hycVar.available_balance.amount <= 0 && hycVar.overall_revenue.amount <= 0 && hycVar.current_balance.amount <= 0)) ? false : true;
    }

    public final boolean b(long j) {
        hyc hycVar;
        wrd j2 = j(j, false);
        return (j2 == null || (hycVar = j2.status) == null || (hycVar.current_balance.amount <= 0 && hycVar.available_balance.amount <= 0 && hycVar.overall_revenue.amount <= 0)) ? false : true;
    }

    public final ayc c(long j) {
        wrd h = h(j, false);
        return h == null ? xci.b(0L) : h.status.current_balance;
    }

    public final ku0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        ku0 ku0Var = (ku0) hashMap.get(valueOf);
        if (ku0Var != null) {
            return ku0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        ku0 ku0Var2 = new ku0(this.a, j);
        hashMap.put(valueOf2, ku0Var2);
        return ku0Var2;
    }

    public final lu0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        lu0 lu0Var = (lu0) hashMap.get(valueOf);
        if (lu0Var != null) {
            return lu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        lu0 lu0Var2 = new lu0(this.a, j);
        hashMap.put(valueOf2, lu0Var2);
        return lu0Var2;
    }

    public final void f(Context context, long j, long j2, xjf xjfVar) {
        ku0 ku0Var = (ku0) this.g.get(Long.valueOf(j));
        byte b = 0;
        if (ku0Var != null) {
            ArrayList arrayList = ku0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((opb) arrayList.get(i)).revoked && ((opb) arrayList.get(i)).bot_id == j2) {
                    xjfVar.a((opb) arrayList.get(i));
                    return;
                }
            }
        }
        bf bfVar = new bf(3, null, context);
        rhe rheVar = new rhe();
        int i2 = this.a;
        rheVar.peer = rd7.w1(i2).n1(j);
        rheVar.bot = rd7.w1(i2).s1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(rheVar, new iu0((Object) this, (Object) bfVar, j2, (Object) xjfVar, (byte) 0));
        bfVar.m0 = true;
        bfVar.setOnCancelListener(new ju0(this, sendRequest, b));
        bfVar.r(200L);
    }

    public final wrd h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        wrd wrdVar = (wrd) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return wrdVar;
        }
        oie oieVar = new oie();
        oieVar.dark = eve.I.o();
        int i = this.a;
        oieVar.peer = rd7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(oieVar, new eu0(this, j, (byte) 1));
        return wrdVar;
    }

    public final long i(long j) {
        hyc hycVar;
        ayc aycVar;
        wrd j2 = j(j, false);
        if (j2 == null || (hycVar = j2.status) == null || (aycVar = hycVar.current_balance) == null) {
            return 0L;
        }
        return aycVar.amount;
    }

    public final wrd j(long j, boolean z) {
        Long l = (Long) this.d.get(Long.valueOf(j));
        wrd wrdVar = (wrd) this.e.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return wrdVar;
        }
        oie oieVar = new oie();
        oieVar.ton = true;
        oieVar.dark = eve.I.o();
        int i = this.a;
        oieVar.peer = rd7.w1(i).n1(j);
        nlb P0 = rd7.w1(i).P0(-j);
        ConnectionsManager.getInstance(i).sendRequest(oieVar, new eu0(this, j, (byte) 0), null, null, 0, P0 != null ? P0.stats_dc : ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        return wrdVar;
    }

    public final mu0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        mu0 mu0Var = (mu0) hashMap.get(valueOf);
        if (mu0Var != null) {
            return mu0Var;
        }
        Long valueOf2 = Long.valueOf(j);
        mu0 mu0Var2 = new mu0();
        hashMap.put(valueOf2, mu0Var2);
        return mu0Var2;
    }

    public final void l(long j) {
        mu0 k = k(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(new m1e(), new hu0(this, (byte) 1));
    }

    public final void o() {
        if (this.k || this.l != null) {
            return;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new u2e(), new hu0(this, (byte) 0));
    }

    public final void p(int i, long j) {
        mu0 k = k(j);
        boolean[] zArr = k.d;
        if (zArr[i] || k.e[i]) {
            return;
        }
        zArr[i] = true;
        tie tieVar = new tie();
        int i2 = this.a;
        tieVar.peer = rd7.w1(i2).n1(j);
        tieVar.inbound = i == 1;
        tieVar.outbound = i == 2;
        String str = k.c[i];
        tieVar.offset = str;
        if (str == null) {
            tieVar.offset = "";
        }
        tieVar.limit = 50;
        ConnectionsManager.getInstance(i2).sendRequest(tieVar, new bi((Object) this, (Object) k, i, j, (byte) 1));
    }

    public final void q(m7d m7dVar) {
        long n2 = pth.n(m7dVar.peer);
        if (n2 >= 0) {
            wrd h = h(n2, true);
            if (h != null) {
                h.status = m7dVar.status;
                jq7.f(this.a).k(jq7.I3, Long.valueOf(n2));
            }
            l(n2);
            return;
        }
        zj1 zj1Var = zj1.w1;
        if (zj1Var == null || zj1Var.s0 != pth.n(m7dVar.peer)) {
            return;
        }
        zj1 zj1Var2 = zj1.w1;
        hyc hycVar = m7dVar.status;
        zj1Var2.M(hycVar.current_balance instanceof cyc, hycVar);
        zj1.w1.K();
    }

    public final void r(long j) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        h(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
    }
}
