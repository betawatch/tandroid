// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tw4 {
    public final int a;
    public final long b;
    public final long c;
    public cwc d;
    public fxc e;
    public cxc f;
    public dxc g;
    public ArrayList h;
    public int i;

    public tw4(int i, cwc cwcVar, bxc bxcVar, fxc fxcVar) {
        this.a = i;
        this.d = cwcVar;
        this.e = fxcVar;
        this.b = cwcVar.id;
        dsb dsbVar = cwcVar.sticker;
        this.c = dsbVar != null ? dsbVar.id : 0L;
        a(bxcVar);
    }

    public final boolean a(bxc bxcVar) {
        int i;
        if (bxcVar instanceof cxc) {
            cxc cxcVar = (cxc) bxcVar;
            if (f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                cxc cxcVar2 = this.f;
                i = cxcVar2 != null ? cxcVar2.version : 0;
            }
            if (cxcVar.version > i) {
                this.f = cxcVar;
                h();
                return true;
            }
        } else if ((bxcVar instanceof dxc) && !f()) {
            this.g = (dxc) bxcVar;
            return true;
        }
        return false;
    }

    public final long b(int i) {
        ArrayList<pfb> arrayList;
        cxc cxcVar = this.f;
        if (cxcVar == null || (arrayList = cxcVar.bid_levels) == null) {
            return e();
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            pfb pfbVar = arrayList.get(i2);
            i2++;
            pfb pfbVar2 = pfbVar;
            if (i <= pfbVar2.pos) {
                return pfbVar2.amount;
            }
        }
        return e();
    }

    public final int c(int i, long j) {
        ArrayList<pfb> arrayList;
        cxc cxcVar = this.f;
        if (cxcVar == null || (arrayList = cxcVar.bid_levels) == null) {
            return -1;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            pfb pfbVar = arrayList.get(i3);
            i3++;
            pfb pfbVar2 = pfbVar;
            long j2 = pfbVar2.amount;
            if (j > j2 || (j == j2 && i <= pfbVar2.date)) {
                return pfbVar2.pos;
            }
            i2 = pfbVar2.pos;
        }
        return i2 + 1;
    }

    public final int d() {
        fxc fxcVar = this.e;
        if (fxcVar.returned) {
            return 3;
        }
        if (fxcVar.bid_amount == 0) {
            return 4;
        }
        return this.i <= this.d.gifts_per_round ? 1 : 2;
    }

    public final long e() {
        cxc cxcVar = this.f;
        if (cxcVar != null) {
            long j = this.e.min_bid_amount;
            if (j > 0) {
                return Math.max(cxcVar.min_bid_amount, j);
            }
        }
        long j2 = this.e.min_bid_amount;
        if (j2 > 0) {
            return j2;
        }
        if (cxcVar != null) {
            return cxcVar.min_bid_amount;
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
        cxc cxcVar = this.f;
        int i = -1;
        if (cxcVar != null) {
            if (cxcVar.top_bidders != null) {
                long e = yhf.h(this.a).e();
                for (int i2 = 0; i2 < this.f.top_bidders.size(); i2++) {
                    if (e == this.f.top_bidders.get(i2).longValue()) {
                        i = i2 + 1;
                        break;
                    }
                }
            }
            fxc fxcVar = this.e;
            long j = fxcVar.bid_amount;
            if (j > 0 && !fxcVar.returned) {
                i = c(fxcVar.bid_date, j);
            }
        }
        this.i = i;
    }
}
