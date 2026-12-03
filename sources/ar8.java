// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ar8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public gu8 f;
    public fu8 g;
    public int h;

    public ar8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        gu8 gu8Var = this.f;
        if (gu8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = gu8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fu8 fu8Var = (fu8) obj;
            String str = ((du8) fu8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = fu8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = fu8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = e21.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        fu8 fu8Var = this.g;
        return fu8Var == null ? "" : ((du8) fu8Var.b.a.get(0)).c;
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
        if (e21.b() || this.a.store_product == null) {
            return bj0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        bj0.h();
        return bj0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (e21.b() || this.a.store_product == null) {
            return bj0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        bj0.h();
        return bj0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (e21.b() || this.a.store_product == null) {
            return bj0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        bj0.h();
        return bj0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = e21.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        fu8 fu8Var = this.g;
        if (fu8Var == null) {
            return 0L;
        }
        return ((du8) fu8Var.b.a.get(0)).b;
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
