// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kq8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public ot8 f;
    public nt8 g;
    public int h;

    public kq8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        ot8 ot8Var = this.f;
        if (ot8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = ot8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nt8 nt8Var = (nt8) obj;
            String str = ((mt8) nt8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = nt8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = nt8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = r11.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        nt8 nt8Var = this.g;
        return nt8Var == null ? "" : ((mt8) nt8Var.b.a.get(0)).c;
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
        if (r11.b() || this.a.store_product == null) {
            return ni0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        ni0.h();
        return ni0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (r11.b() || this.a.store_product == null) {
            return ni0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        ni0.h();
        return ni0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (r11.b() || this.a.store_product == null) {
            return ni0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        ni0.h();
        return ni0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = r11.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        nt8 nt8Var = this.g;
        if (nt8Var == null) {
            return 0L;
        }
        return ((mt8) nt8Var.b.a.get(0)).b;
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
