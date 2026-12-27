// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.Comparator$-CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g55 extends ii0 {
    public static volatile g55[] h = new g55[4];
    public final si4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final cp9 f;

    public g55(int i) {
        super(i);
        this.a = new si4((byte) 24);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new cp9(0, false);
    }

    public static g55 c(int i) {
        g55 g55Var;
        g55 g55Var2 = h[i];
        if (g55Var2 != null) {
            return g55Var2;
        }
        synchronized (g55.class) {
            g55Var = h[i];
            if (g55Var == null) {
                g55[] g55VarArr = h;
                g55 g55Var3 = new g55(i);
                g55VarArr[i] = g55Var3;
                g55Var = g55Var3;
            }
        }
        return g55Var;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        d55 d = d(starGift.id);
        c55 c55Var = d.b;
        if (c55Var == null) {
            c55 c55Var2 = new c55(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = c55Var2;
            c55Var2.h = d.c;
        } else {
            c55Var.d = starGift;
            c55Var.a(starGiftAuctionState);
            c55 c55Var3 = d.b;
            c55Var3.e = tL_StarGiftAuctionUserState;
            c55Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final c55 b(long j) {
        d55 d55Var = (d55) this.b.get(j);
        if (d55Var != null) {
            return d55Var.b;
        }
        return null;
    }

    public final d55 d(long j) {
        LongSparseArray longSparseArray = this.b;
        d55 d55Var = (d55) longSparseArray.get(j);
        if (d55Var != null) {
            return d55Var;
        }
        d55 d55Var2 = new d55(j);
        longSparseArray.put(j, d55Var2);
        return d55Var2;
    }

    public final void e(long j, ege egeVar) {
        c55 c55Var;
        d55 d55Var = (d55) this.b.get(j);
        if (d55Var == null || (c55Var = d55Var.b) == null) {
            egeVar.a(null);
            return;
        }
        ArrayList arrayList = d55Var.g;
        if (arrayList != null && c55Var.e.acquired_count == arrayList.size()) {
            egeVar.a(d55Var.g);
            return;
        }
        qcd qcdVar = new qcd();
        qcdVar.gift_id = j;
        getConnectionsManager().sendRequestTyped(qcdVar, new oc((byte) 0), new o((Object) this, (Object) egeVar, (Object) d55Var, (byte) 9));
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        d55 d55Var = (d55) this.b.get(j);
        if (d55Var == null || !d55Var.e) {
            return;
        }
        yi2 yi2Var = new yi2((Object) this, (Object) d55Var, j, (byte) 24);
        d55Var.d = yi2Var;
        an.i3(yi2Var, tL_StarGiftAuctionState.timeout * 1000);
    }

    public final void g(long j) {
        Iterator it;
        c55 b = b(j);
        si4 si4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) si4Var.c)) {
            cp9 cp9Var = (cp9) ((HashMap) si4Var.c).get(valueOf);
            it = cp9Var != null ? cp9Var.iterator() : null;
        }
        if (b == null || it == null) {
            return;
        }
        while (it.hasNext()) {
            ((f55) it.next()).q(b);
        }
    }

    public final void h(udc udcVar) {
        c55 c55Var;
        d55 d55Var = (d55) this.b.get(udcVar.gift_id);
        if (d55Var == null || (c55Var = d55Var.b) == null || !c55Var.a(udcVar.state)) {
            return;
        }
        o();
        g(d55Var.a);
    }

    public final void i(vdc vdcVar) {
        c55 c55Var;
        d55 d55Var = (d55) this.b.get(vdcVar.gift_id);
        if (d55Var == null || (c55Var = d55Var.b) == null) {
            return;
        }
        c55Var.e = vdcVar.user_state;
        c55Var.h();
        o();
        g(d55Var.a);
    }

    public final void j(long j, ege egeVar) {
        tcd tcdVar = new tcd();
        tcdVar.gift_id = j;
        byte b = 0;
        getConnectionsManager().sendRequestTyped(tcdVar, new oc(b), new b55(egeVar, b));
    }

    public final void k(long j, h10 h10Var, long j2, y00 y00Var) {
        d55 d55Var = (d55) this.b.get(j);
        if (d55Var == null || d55Var.f) {
            y00Var.a(Boolean.FALSE, null);
            return;
        }
        byte b = 0;
        if (!tfb.v(this.currentAccount, false).e) {
            tfb.v(this.currentAccount, false).o(new z45(this, y00Var, j, h10Var, j2));
            return;
        }
        c55 c55Var = d55Var.b;
        boolean z = c55Var != null && c55Var.e.bid_amount > 0;
        d55Var.f = true;
        icd icdVar = new icd();
        TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
        tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
        tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
        tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
        if (h10Var != null) {
            long j3 = h10Var.a;
            if (j3 == 0) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            } else {
                tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().n1(j3);
            }
            tL_inputInvoiceStarGiftAuctionBid.message = h10Var.c;
            tL_inputInvoiceStarGiftAuctionBid.hide_name = h10Var.b;
        } else if (!z) {
            tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
        }
        icdVar.invoice = tL_inputInvoiceStarGiftAuctionBid;
        getConnectionsManager().sendRequestTyped(icdVar, new oc(b), new ex0((Object) this, (Object) y00Var, (Object) d55Var, (Object) icdVar, (byte) 1));
    }

    public final c55 l(long j, f55 f55Var) {
        si4 si4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) si4Var.c)) {
            cp9 cp9Var = (cp9) ((HashMap) si4Var.c).get(valueOf);
            if (cp9Var == null) {
                cp9Var = (cp9) si4Var.b;
                if (cp9Var != null) {
                    si4Var.b = cp9Var.h;
                    cp9Var.h = null;
                } else {
                    cp9Var = new cp9(0, false);
                }
                ((HashMap) si4Var.c).put(valueOf, cp9Var);
            }
            cp9Var.add(f55Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        d55 d = d(j);
        d.e = true;
        yi2 yi2Var = d.d;
        if (yi2Var != null) {
            an.r(yi2Var);
            d.d = null;
        }
        rcd rcdVar = new rcd();
        v3c v3cVar = new v3c();
        v3cVar.gift_id = d.a;
        rcdVar.auction = v3cVar;
        c55 c55Var = d.b;
        byte b = 0;
        if (c55Var != null) {
            if (c55Var.f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = c55Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            rcdVar.version = i;
            getConnectionsManager().sendRequestTyped(rcdVar, new oc(b), new y00((Object) this, j, (byte) 2));
        }
        i = 0;
        rcdVar.version = i;
        getConnectionsManager().sendRequestTyped(rcdVar, new oc(b), new y00((Object) this, j, (byte) 2));
    }

    public final void n(long j, f55 f55Var) {
        si4 si4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) si4Var.c)) {
            cp9 cp9Var = (cp9) ((HashMap) si4Var.c).get(valueOf);
            if (cp9Var != null) {
                cp9Var.remove(f55Var);
                if (cp9Var.isEmpty()) {
                    ((HashMap) si4Var.c).remove(valueOf);
                    cp9Var.h = (cp9) si4Var.b;
                    si4Var.b = cp9Var;
                }
            }
        }
        d55 d55Var = (d55) this.b.get(j);
        if (d55Var != null) {
            d55Var.e = this.a.p(Long.valueOf(j));
            yi2 yi2Var = d55Var.d;
            if (yi2Var != null) {
                an.r(yi2Var);
                d55Var.d = null;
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
            d55 d55Var = (d55) longSparseArray.valueAt(i);
            c55 c55Var = d55Var.b;
            if (c55Var != null && !c55Var.f()) {
                c55 c55Var2 = d55Var.b;
                if (c55Var2.e.bid_amount > 0) {
                    arrayList.add(c55Var2);
                }
            }
        }
        List.-EL.sort(arrayList, Comparator$-CC.comparingInt(new ho((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((e55) it.next()).c(arrayList);
        }
        q28.f(this.currentAccount).k(q28.X3, new Object[0]);
    }
}
