// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gp8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public ls8 f;
    public ks8 g;
    public int h;

    public gp8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        ls8 ls8Var = this.f;
        if (ls8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = ls8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ks8 ks8Var = (ks8) obj;
            String str = ((js8) ks8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = ks8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = ks8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = g11.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        ks8 ks8Var = this.g;
        return ks8Var == null ? "" : ((js8) ks8Var.b.a.get(0)).c;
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
        if (g11.b() || this.a.store_product == null) {
            return di0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        di0.h();
        return di0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (g11.b() || this.a.store_product == null) {
            return di0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        di0.h();
        return di0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (g11.b() || this.a.store_product == null) {
            return di0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        di0.h();
        return di0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = g11.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        ks8 ks8Var = this.g;
        if (ks8Var == null) {
            return 0L;
        }
        return ((js8) ks8Var.b.a.get(0)).b;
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
