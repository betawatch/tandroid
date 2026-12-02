// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class lq8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public pt8 f;
    public ot8 g;
    public int h;

    public lq8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        pt8 pt8Var = this.f;
        if (pt8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = pt8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ot8 ot8Var = (ot8) obj;
            String str = ((nt8) ot8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = ot8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = ot8Var;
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
        ot8 ot8Var = this.g;
        return ot8Var == null ? "" : ((nt8) ot8Var.b.a.get(0)).c;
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
        ot8 ot8Var = this.g;
        if (ot8Var == null) {
            return 0L;
        }
        return ((nt8) ot8Var.b.a.get(0)).b;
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
