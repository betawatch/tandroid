// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c15 {
    public final int a;
    public final long b;
    public final long c;
    public TL_stars.StarGift d;
    public gqc e;
    public dqc f;
    public eqc g;
    public ArrayList h;
    public int i;

    public c15(int i, TL_stars.StarGift starGift, cqc cqcVar, gqc gqcVar) {
        this.a = i;
        this.d = starGift;
        this.e = gqcVar;
        this.b = starGift.id;
        TLRPC.Document document = starGift.sticker;
        this.c = document != null ? document.id : 0L;
        a(cqcVar);
    }

    public final boolean a(cqc cqcVar) {
        int i;
        if (cqcVar instanceof dqc) {
            dqc dqcVar = (dqc) cqcVar;
            if (f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                dqc dqcVar2 = this.f;
                i = dqcVar2 != null ? dqcVar2.version : 0;
            }
            if (dqcVar.version > i) {
                this.f = dqcVar;
                h();
                return true;
            }
        } else if ((cqcVar instanceof eqc) && !f()) {
            this.g = (eqc) cqcVar;
            return true;
        }
        return false;
    }

    public final long b(int i) {
        ArrayList<zpb> arrayList;
        dqc dqcVar = this.f;
        if (dqcVar == null || (arrayList = dqcVar.bid_levels) == null) {
            return e();
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            zpb zpbVar = arrayList.get(i2);
            i2++;
            zpb zpbVar2 = zpbVar;
            if (i <= zpbVar2.pos) {
                return zpbVar2.amount;
            }
        }
        return e();
    }

    public final int c(int i, long j) {
        ArrayList<zpb> arrayList;
        dqc dqcVar = this.f;
        if (dqcVar == null || (arrayList = dqcVar.bid_levels) == null) {
            return -1;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            zpb zpbVar = arrayList.get(i3);
            i3++;
            zpb zpbVar2 = zpbVar;
            long j2 = zpbVar2.amount;
            if (j > j2 || (j == j2 && i <= zpbVar2.date)) {
                return zpbVar2.pos;
            }
            i2 = zpbVar2.pos;
        }
        return i2 + 1;
    }

    public final int d() {
        gqc gqcVar = this.e;
        if (gqcVar.returned) {
            return 3;
        }
        if (gqcVar.bid_amount == 0) {
            return 4;
        }
        return this.i <= this.d.gifts_per_round ? 1 : 2;
    }

    public final long e() {
        dqc dqcVar = this.f;
        if (dqcVar != null) {
            long j = this.e.min_bid_amount;
            if (j > 0) {
                return Math.max(dqcVar.min_bid_amount, j);
            }
        }
        long j2 = this.e.min_bid_amount;
        if (j2 > 0) {
            return j2;
        }
        if (dqcVar != null) {
            return dqcVar.min_bid_amount;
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
        dqc dqcVar = this.f;
        int i = -1;
        if (dqcVar != null) {
            if (dqcVar.top_bidders != null) {
                long e = b6f.h(this.a).e();
                for (int i2 = 0; i2 < this.f.top_bidders.size(); i2++) {
                    if (e == this.f.top_bidders.get(i2).longValue()) {
                        i = i2 + 1;
                        break;
                    }
                }
            }
            gqc gqcVar = this.e;
            long j = gqcVar.bid_amount;
            if (j > 0 && !gqcVar.returned) {
                i = c(gqcVar.bid_date, j);
            }
        }
        this.i = i;
    }
}
