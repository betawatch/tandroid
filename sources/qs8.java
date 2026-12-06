// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qs8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public sv8 f;
    public rv8 g;
    public int h;

    public qs8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        sv8 sv8Var = this.f;
        if (sv8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = sv8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rv8 rv8Var = (rv8) obj;
            String str = ((qv8) rv8Var.b.b.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = rv8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = rv8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = j21.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        rv8 rv8Var = this.g;
        return rv8Var == null ? "" : ((qv8) rv8Var.b.b.get(0)).c;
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
        if (j21.b() || this.a.store_product == null) {
            return gj0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        gj0.h();
        return gj0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (j21.b() || this.a.store_product == null) {
            return gj0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        gj0.h();
        return gj0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (j21.b() || this.a.store_product == null) {
            return gj0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        gj0.h();
        return gj0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = j21.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        rv8 rv8Var = this.g;
        if (rv8Var == null) {
            return 0L;
        }
        return ((qv8) rv8Var.b.b.get(0)).b;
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
