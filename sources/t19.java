// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t19 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public x49 f;
    public w49 g;
    public int h;

    public t19(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        x49 x49Var = this.f;
        if (x49Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = x49Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w49 w49Var = (w49) obj;
            String str = ((v49) w49Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = w49Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = w49Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = z31.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        w49 w49Var = this.g;
        return w49Var == null ? "" : ((v49) w49Var.b.a.get(0)).c;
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
        if (z31.b() || this.a.store_product == null) {
            return vk0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        vk0.h();
        return vk0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (z31.b() || this.a.store_product == null) {
            return vk0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        vk0.h();
        return vk0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (z31.b() || this.a.store_product == null) {
            return vk0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        vk0.h();
        return vk0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = z31.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        w49 w49Var = this.g;
        if (w49Var == null) {
            return 0L;
        }
        return ((v49) w49Var.b.a.get(0)).b;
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
