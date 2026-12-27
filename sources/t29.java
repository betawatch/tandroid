// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t29 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public w59 f;
    public v59 g;
    public int h;

    public t29(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        w59 w59Var = this.f;
        if (w59Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = w59Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v59 v59Var = (v59) obj;
            String str = ((u59) v59Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = v59Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = v59Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = a41.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        v59 v59Var = this.g;
        return v59Var == null ? "" : ((u59) v59Var.b.a.get(0)).c;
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
        if (a41.b() || this.a.store_product == null) {
            return vk0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        vk0.h();
        return vk0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (a41.b() || this.a.store_product == null) {
            return vk0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        vk0.h();
        return vk0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (a41.b() || this.a.store_product == null) {
            return vk0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        vk0.h();
        return vk0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = a41.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        v59 v59Var = this.g;
        if (v59Var == null) {
            return 0L;
        }
        return ((u59) v59Var.b.a.get(0)).b;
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
