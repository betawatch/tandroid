// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ny4 {
    public final int a;
    public final long b;
    public final long c;
    public fwc d;
    public ixc e;
    public fxc f;
    public gxc g;
    public ArrayList h;
    public int i;

    public ny4(int i, fwc fwcVar, exc excVar, ixc ixcVar) {
        this.a = i;
        this.d = fwcVar;
        this.e = ixcVar;
        this.b = fwcVar.id;
        TLRPC.Document document = fwcVar.sticker;
        this.c = document != null ? document.id : 0L;
        a(excVar);
    }

    public final boolean a(exc excVar) {
        int i;
        if (excVar instanceof fxc) {
            fxc fxcVar = (fxc) excVar;
            if (f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                fxc fxcVar2 = this.f;
                i = fxcVar2 != null ? fxcVar2.version : 0;
            }
            if (fxcVar.version > i) {
                this.f = fxcVar;
                h();
                return true;
            }
        } else if ((excVar instanceof gxc) && !f()) {
            this.g = (gxc) excVar;
            return true;
        }
        return false;
    }

    public final long b(int i) {
        ArrayList<xkb> arrayList;
        fxc fxcVar = this.f;
        if (fxcVar == null || (arrayList = fxcVar.bid_levels) == null) {
            return e();
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            xkb xkbVar = arrayList.get(i2);
            i2++;
            xkb xkbVar2 = xkbVar;
            if (i <= xkbVar2.pos) {
                return xkbVar2.amount;
            }
        }
        return e();
    }

    public final int c(int i, long j) {
        ArrayList<xkb> arrayList;
        fxc fxcVar = this.f;
        if (fxcVar == null || (arrayList = fxcVar.bid_levels) == null) {
            return -1;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            xkb xkbVar = arrayList.get(i3);
            i3++;
            xkb xkbVar2 = xkbVar;
            long j2 = xkbVar2.amount;
            if (j > j2 || (j == j2 && i <= xkbVar2.date)) {
                return xkbVar2.pos;
            }
            i2 = xkbVar2.pos;
        }
        return i2 + 1;
    }

    public final int d() {
        ixc ixcVar = this.e;
        if (ixcVar.returned) {
            return 3;
        }
        if (ixcVar.bid_amount == 0) {
            return 4;
        }
        return this.i <= this.d.gifts_per_round ? 1 : 2;
    }

    public final long e() {
        fxc fxcVar = this.f;
        if (fxcVar != null) {
            long j = this.e.min_bid_amount;
            if (j > 0) {
                return Math.max(fxcVar.min_bid_amount, j);
            }
        }
        long j2 = this.e.min_bid_amount;
        if (j2 > 0) {
            return j2;
        }
        if (fxcVar != null) {
            return fxcVar.min_bid_amount;
        }
        return 0L;
    }

    public final boolean f() {
        return this.g != null;
    }

    public final boolean g(int i) {
        return this.d.auction_start_date > i;
    }

    public final void h() {
        fxc fxcVar = this.f;
        int i = -1;
        if (fxcVar != null) {
            if (fxcVar.top_bidders != null) {
                long e = zhf.h(this.a).e();
                for (int i2 = 0; i2 < this.f.top_bidders.size(); i2++) {
                    if (e == this.f.top_bidders.get(i2).longValue()) {
                        i = i2 + 1;
                        break;
                    }
                }
            }
            ixc ixcVar = this.e;
            long j = ixcVar.bid_amount;
            if (j > 0 && !ixcVar.returned) {
                i = c(ixcVar.bid_date, j);
            }
        }
        this.i = i;
    }
}
