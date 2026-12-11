// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lt8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public ow8 f;
    public nw8 g;
    public int h;

    public lt8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        ow8 ow8Var = this.f;
        if (ow8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = ow8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nw8 nw8Var = (nw8) obj;
            String str = ((mw8) nw8Var.b.b.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = nw8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = nw8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = o21.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        nw8 nw8Var = this.g;
        return nw8Var == null ? "" : ((mw8) nw8Var.b.b.get(0)).c;
    }

    public final int c() {
        if (this.b == 0) {
            if (h() == 0) {
                return 0;
            }
            if (this.e != 0) {
                int i = (int) ((1.0d - (i() / this.e)) * 100.0d);
                this.b = i;
                if (i == 0) {
                    this.b = -1;
                }
            }
        }
        return this.b;
    }

    public final String d() {
        if (o21.b() || this.a.store_product == null) {
            return mj0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        mj0.h();
        return mj0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (o21.b() || this.a.store_product == null) {
            return mj0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        mj0.h();
        return mj0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (o21.b() || this.a.store_product == null) {
            return mj0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        mj0.h();
        return mj0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = o21.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        nw8 nw8Var = this.g;
        if (nw8Var == null) {
            return 0L;
        }
        return ((mw8) nw8Var.b.b.get(0)).b;
    }

    public final long h() {
        if (this.c == 0) {
            long g = g();
            if (g != 0) {
                this.c = g / this.a.months;
            }
        }
        return this.c;
    }

    public final long i() {
        if (this.d == 0) {
            long g = g();
            if (g != 0) {
                this.d = (long) ((g / this.a.months) * 12.0d);
            }
        }
        return this.d;
    }
}
