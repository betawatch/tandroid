// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.Comparator$-CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g15 extends ph0 {
    public static volatile g15[] h = new g15[4];
    public final jf4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final wg9 f;

    public g15(int i) {
        super(i);
        this.a = new jf4((byte) 29);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new wg9(0, false);
    }

    public static g15 c(int i) {
        g15 g15Var;
        g15 g15Var2 = h[i];
        if (g15Var2 != null) {
            return g15Var2;
        }
        synchronized (g15.class) {
            g15Var = h[i];
            if (g15Var == null) {
                g15[] g15VarArr = h;
                g15 g15Var3 = new g15(i);
                g15VarArr[i] = g15Var3;
                g15Var = g15Var3;
            }
        }
        return g15Var;
    }

    public final void a(TL_stars.StarGift starGift, cqc cqcVar, gqc gqcVar) {
        d15 d = d(starGift.id);
        c15 c15Var = d.b;
        if (c15Var == null) {
            c15 c15Var2 = new c15(this.currentAccount, starGift, cqcVar, gqcVar);
            d.b = c15Var2;
            c15Var2.h = d.c;
        } else {
            c15Var.d = starGift;
            c15Var.a(cqcVar);
            c15 c15Var3 = d.b;
            c15Var3.e = gqcVar;
            c15Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final c15 b(long j) {
        d15 d15Var = (d15) this.b.get(j);
        if (d15Var != null) {
            return d15Var.b;
        }
        return null;
    }

    public final d15 d(long j) {
        LongSparseArray longSparseArray = this.b;
        d15 d15Var = (d15) longSparseArray.get(j);
        if (d15Var != null) {
            return d15Var;
        }
        d15 d15Var2 = new d15(j);
        longSparseArray.put(j, d15Var2);
        return d15Var2;
    }

    public final void e(long j, d8f d8fVar) {
        c15 c15Var;
        d15 d15Var = (d15) this.b.get(j);
        if (d15Var == null || (c15Var = d15Var.b) == null) {
            d8fVar.a(null);
            return;
        }
        ArrayList arrayList = d15Var.g;
        if (arrayList != null && c15Var.e.acquired_count == arrayList.size()) {
            d8fVar.a(d15Var.g);
            return;
        }
        y5e y5eVar = new y5e();
        y5eVar.gift_id = j;
        getConnectionsManager().sendRequestTyped(y5eVar, new lc((byte) 0), new p((Object) this, (Object) d8fVar, (Object) d15Var, (byte) 9));
    }

    public final void f(long j, nfd nfdVar) {
        a(nfdVar.gift, nfdVar.state, nfdVar.user_state);
        d15 d15Var = (d15) this.b.get(j);
        if (d15Var == null || !d15Var.e) {
            return;
        }
        ng2 ng2Var = new ng2((Object) this, (Object) d15Var, j, (byte) 24);
        d15Var.d = ng2Var;
        nm.i3(ng2Var, nfdVar.timeout * 1000);
    }

    public final void g(long j) {
        Iterator it;
        c15 b = b(j);
        jf4 jf4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jf4Var.c)) {
            wg9 wg9Var = (wg9) ((HashMap) jf4Var.c).get(valueOf);
            it = wg9Var != null ? wg9Var.iterator() : null;
        }
        if (b == null || it == null) {
            return;
        }
        while (it.hasNext()) {
            ((f15) it.next()).q(b);
        }
    }

    public final void h(eyc eycVar) {
        c15 c15Var;
        d15 d15Var = (d15) this.b.get(eycVar.gift_id);
        if (d15Var == null || (c15Var = d15Var.b) == null || !c15Var.a(eycVar.state)) {
            return;
        }
        o();
        g(d15Var.a);
    }

    public final void i(fyc fycVar) {
        c15 c15Var;
        d15 d15Var = (d15) this.b.get(fycVar.gift_id);
        if (d15Var == null || (c15Var = d15Var.b) == null) {
            return;
        }
        c15Var.e = fycVar.user_state;
        c15Var.h();
        o();
        g(d15Var.a);
    }

    public final void j(long j, d8f d8fVar) {
        b6e b6eVar = new b6e();
        b6eVar.gift_id = j;
        byte b = 0;
        getConnectionsManager().sendRequestTyped(b6eVar, new lc(b), new b15(d8fVar, b));
    }

    public final void k(long j, s00 s00Var, long j2, j00 j00Var) {
        d15 d15Var = (d15) this.b.get(j);
        if (d15Var == null || d15Var.f) {
            j00Var.a(Boolean.FALSE, null);
            return;
        }
        byte b = 0;
        if (!o5b.v(this.currentAccount, false).e) {
            o5b.v(this.currentAccount, false).o(new z05(this, j00Var, j, s00Var, j2));
            return;
        }
        c15 c15Var = d15Var.b;
        boolean z = c15Var != null && c15Var.e.bid_amount > 0;
        d15Var.f = true;
        q5e q5eVar = new q5e();
        t4c t4cVar = new t4c();
        t4cVar.gift_id = j;
        t4cVar.bid_amount = j2;
        t4cVar.update_bid = z;
        if (s00Var != null) {
            long j3 = s00Var.a;
            if (j3 == 0) {
                t4cVar.peer = new y5c();
            } else {
                t4cVar.peer = getMessagesController().n1(j3);
            }
            t4cVar.message = s00Var.c;
            t4cVar.hide_name = s00Var.b;
        } else if (!z) {
            t4cVar.peer = new y5c();
            t4cVar.hide_name = false;
        }
        q5eVar.invoice = t4cVar;
        getConnectionsManager().sendRequestTyped(q5eVar, new lc(b), new ew0((Object) this, (Object) j00Var, (Object) d15Var, (Object) q5eVar, (byte) 1));
    }

    public final c15 l(long j, f15 f15Var) {
        jf4 jf4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jf4Var.c)) {
            wg9 wg9Var = (wg9) ((HashMap) jf4Var.c).get(valueOf);
            if (wg9Var == null) {
                wg9Var = (wg9) jf4Var.b;
                if (wg9Var != null) {
                    jf4Var.b = wg9Var.h;
                    wg9Var.h = null;
                } else {
                    wg9Var = new wg9(0, false);
                }
                ((HashMap) jf4Var.c).put(valueOf, wg9Var);
            }
            wg9Var.add(f15Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        d15 d = d(j);
        d.e = true;
        ng2 ng2Var = d.d;
        if (ng2Var != null) {
            nm.r(ng2Var);
            d.d = null;
        }
        z5e z5eVar = new z5e();
        v7c v7cVar = new v7c();
        v7cVar.gift_id = d.a;
        z5eVar.auction = v7cVar;
        c15 c15Var = d.b;
        byte b = 0;
        if (c15Var != null) {
            if (c15Var.f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                dqc dqcVar = c15Var.f;
                if (dqcVar != null) {
                    i = dqcVar.version;
                }
            }
            z5eVar.version = i;
            getConnectionsManager().sendRequestTyped(z5eVar, new lc(b), new j00((Object) this, j, (byte) 2));
        }
        i = 0;
        z5eVar.version = i;
        getConnectionsManager().sendRequestTyped(z5eVar, new lc(b), new j00((Object) this, j, (byte) 2));
    }

    public final void n(long j, f15 f15Var) {
        jf4 jf4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jf4Var.c)) {
            wg9 wg9Var = (wg9) ((HashMap) jf4Var.c).get(valueOf);
            if (wg9Var != null) {
                wg9Var.remove(f15Var);
                if (wg9Var.isEmpty()) {
                    ((HashMap) jf4Var.c).remove(valueOf);
                    wg9Var.h = (wg9) jf4Var.b;
                    jf4Var.b = wg9Var;
                }
            }
        }
        d15 d15Var = (d15) this.b.get(j);
        if (d15Var != null) {
            d15Var.e = this.a.M(Long.valueOf(j));
            ng2 ng2Var = d15Var.d;
            if (ng2Var != null) {
                nm.r(ng2Var);
                d15Var.d = null;
            }
        }
    }

    public final void o() {
        SharedPreferences sharedPreferences = getMessagesController().d4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastGiftAuctionTimeUpdate", System.currentTimeMillis()).apply();
        }
        ArrayList arrayList = this.c;
        arrayList.clear();
        LongSparseArray longSparseArray = this.b;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            d15 d15Var = (d15) longSparseArray.valueAt(i);
            c15 c15Var = d15Var.b;
            if (c15Var != null && !c15Var.f()) {
                c15 c15Var2 = d15Var.b;
                if (c15Var2.e.bid_amount > 0) {
                    arrayList.add(c15Var2);
                }
            }
        }
        List.-EL.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((e15) it.next()).c(arrayList);
        }
        yv7.f(this.currentAccount).k(yv7.X3, new Object[0]);
    }
}
