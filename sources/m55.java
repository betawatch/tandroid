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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getStarGiftAuctionAcquiredGifts;
import org.telegram.tlgen.TLMethod_payments_getStarGiftAuctionState;
import org.telegram.tlgen.TLMethod_payments_getStarGiftUpgradeAttributes;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m55 extends li0 {
    public static volatile m55[] h = new m55[4];
    public final aj4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final hq9 f;

    public m55(int i) {
        super(i);
        this.a = new aj4((byte) 24);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new hq9(0, false);
    }

    public static m55 c(int i) {
        m55 m55Var;
        m55 m55Var2 = h[i];
        if (m55Var2 != null) {
            return m55Var2;
        }
        synchronized (m55.class) {
            m55Var = h[i];
            if (m55Var == null) {
                m55[] m55VarArr = h;
                m55 m55Var3 = new m55(i);
                m55VarArr[i] = m55Var3;
                m55Var = m55Var3;
            }
        }
        return m55Var;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        j55 d = d(starGift.id);
        i55 i55Var = d.b;
        if (i55Var == null) {
            i55 i55Var2 = new i55(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = i55Var2;
            i55Var2.h = d.c;
        } else {
            i55Var.d = starGift;
            i55Var.a(starGiftAuctionState);
            i55 i55Var3 = d.b;
            i55Var3.e = tL_StarGiftAuctionUserState;
            i55Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final i55 b(long j) {
        j55 j55Var = (j55) this.b.get(j);
        if (j55Var != null) {
            return j55Var.b;
        }
        return null;
    }

    public final j55 d(long j) {
        LongSparseArray longSparseArray = this.b;
        j55 j55Var = (j55) longSparseArray.get(j);
        if (j55Var != null) {
            return j55Var;
        }
        j55 j55Var2 = new j55(j);
        longSparseArray.put(j, j55Var2);
        return j55Var2;
    }

    public final void e(long j, kyc kycVar) {
        i55 i55Var;
        j55 j55Var = (j55) this.b.get(j);
        if (j55Var == null || (i55Var = j55Var.b) == null) {
            kycVar.a(null);
            return;
        }
        ArrayList arrayList = j55Var.g;
        if (arrayList != null && i55Var.e.acquired_count == arrayList.size()) {
            kycVar.a(j55Var.g);
            return;
        }
        TLMethod_payments_getStarGiftAuctionAcquiredGifts tLMethod_payments_getStarGiftAuctionAcquiredGifts = new TLMethod_payments_getStarGiftAuctionAcquiredGifts();
        tLMethod_payments_getStarGiftAuctionAcquiredGifts.gift_id = j;
        getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionAcquiredGifts, new oc((byte) 0), new o((Object) this, (Object) kycVar, (Object) j55Var, (byte) 9));
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        j55 j55Var = (j55) this.b.get(j);
        if (j55Var == null || !j55Var.e) {
            return;
        }
        ij2 ij2Var = new ij2((Object) this, (Object) j55Var, j, (byte) 24);
        j55Var.d = ij2Var;
        cn.h3(ij2Var, tL_StarGiftAuctionState.timeout * 1000);
    }

    public final void g(long j) {
        Iterator it;
        i55 b = b(j);
        aj4 aj4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) aj4Var.c)) {
            hq9 hq9Var = (hq9) ((HashMap) aj4Var.c).get(valueOf);
            it = hq9Var != null ? hq9Var.iterator() : null;
        }
        if (b == null || it == null) {
            return;
        }
        while (it.hasNext()) {
            ((l55) it.next()).q(b);
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        i55 i55Var;
        j55 j55Var = (j55) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (j55Var == null || (i55Var = j55Var.b) == null || !i55Var.a(tL_updateStarGiftAuctionState.state)) {
            return;
        }
        o();
        g(j55Var.a);
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        i55 i55Var;
        j55 j55Var = (j55) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (j55Var == null || (i55Var = j55Var.b) == null) {
            return;
        }
        i55Var.e = tL_updateStarGiftAuctionUserState.user_state;
        i55Var.h();
        o();
        g(j55Var.a);
    }

    public final void j(long j, kyc kycVar) {
        TLMethod_payments_getStarGiftUpgradeAttributes tLMethod_payments_getStarGiftUpgradeAttributes = new TLMethod_payments_getStarGiftUpgradeAttributes();
        tLMethod_payments_getStarGiftUpgradeAttributes.gift_id = j;
        byte b = 0;
        getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftUpgradeAttributes, new oc(b), new h55(kycVar, b));
    }

    public final void k(long j, j10 j10Var, long j2, a10 a10Var) {
        j55 j55Var = (j55) this.b.get(j);
        if (j55Var == null || j55Var.f) {
            a10Var.a(Boolean.FALSE, null);
            return;
        }
        byte b = 0;
        if (!ygb.v(this.currentAccount, false).e) {
            ygb.v(this.currentAccount, false).o(new f55(this, a10Var, j, j10Var, j2));
            return;
        }
        i55 i55Var = j55Var.b;
        boolean z = i55Var != null && i55Var.e.bid_amount > 0;
        j55Var.f = true;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
        tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
        tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
        tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
        if (j10Var != null) {
            long j3 = j10Var.a;
            if (j3 == 0) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            } else {
                tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().m1(j3);
            }
            tL_inputInvoiceStarGiftAuctionBid.message = j10Var.c;
            tL_inputInvoiceStarGiftAuctionBid.hide_name = j10Var.b;
        } else if (!z) {
            tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
        getConnectionsManager().sendRequestTyped(tLMethod_payments_getPaymentForm, new oc(b), new jx0((Object) this, (Object) a10Var, (Object) j55Var, (Object) tLMethod_payments_getPaymentForm, (byte) 1));
    }

    public final i55 l(long j, l55 l55Var) {
        aj4 aj4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) aj4Var.c)) {
            hq9 hq9Var = (hq9) ((HashMap) aj4Var.c).get(valueOf);
            if (hq9Var == null) {
                hq9Var = (hq9) aj4Var.b;
                if (hq9Var != null) {
                    aj4Var.b = hq9Var.h;
                    hq9Var.h = null;
                } else {
                    hq9Var = new hq9(0, false);
                }
                ((HashMap) aj4Var.c).put(valueOf, hq9Var);
            }
            hq9Var.add(l55Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        j55 d = d(j);
        d.e = true;
        ij2 ij2Var = d.d;
        if (ij2Var != null) {
            cn.r(ij2Var);
            d.d = null;
        }
        TLMethod_payments_getStarGiftAuctionState tLMethod_payments_getStarGiftAuctionState = new TLMethod_payments_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tLMethod_payments_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        i55 i55Var = d.b;
        byte b = 0;
        if (i55Var != null) {
            if (i55Var.f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = i55Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tLMethod_payments_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new oc(b), new a10((Object) this, j, (byte) 2));
        }
        i = 0;
        tLMethod_payments_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new oc(b), new a10((Object) this, j, (byte) 2));
    }

    public final void n(long j, l55 l55Var) {
        aj4 aj4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) aj4Var.c)) {
            hq9 hq9Var = (hq9) ((HashMap) aj4Var.c).get(valueOf);
            if (hq9Var != null) {
                hq9Var.remove(l55Var);
                if (hq9Var.isEmpty()) {
                    ((HashMap) aj4Var.c).remove(valueOf);
                    hq9Var.h = (hq9) aj4Var.b;
                    aj4Var.b = hq9Var;
                }
            }
        }
        j55 j55Var = (j55) this.b.get(j);
        if (j55Var != null) {
            j55Var.e = this.a.p(Long.valueOf(j));
            ij2 ij2Var = j55Var.d;
            if (ij2Var != null) {
                cn.r(ij2Var);
                j55Var.d = null;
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
            j55 j55Var = (j55) longSparseArray.valueAt(i);
            i55 i55Var = j55Var.b;
            if (i55Var != null && !i55Var.f()) {
                i55 i55Var2 = j55Var.b;
                if (i55Var2.e.bid_amount > 0) {
                    arrayList.add(i55Var2);
                }
            }
        }
        List.-EL.sort(arrayList, Comparator$-CC.comparingInt(new jo((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((k55) it.next()).c(arrayList);
        }
        j38.f(this.currentAccount).k(j38.X3, new Object[0]);
    }
}
