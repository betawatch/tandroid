// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class go8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public kr8 f;
    public jr8 g;
    public int h;

    public go8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        kr8 kr8Var = this.f;
        if (kr8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = kr8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jr8 jr8Var = (jr8) obj;
            String str = ((ir8) jr8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = jr8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = jr8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = f21.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        jr8 jr8Var = this.g;
        return jr8Var == null ? "" : ((ir8) jr8Var.b.a.get(0)).c;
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
        if (f21.b() || this.a.store_product == null) {
            return dj0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        dj0.h();
        return dj0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (f21.b() || this.a.store_product == null) {
            return dj0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        dj0.h();
        return dj0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (f21.b() || this.a.store_product == null) {
            return dj0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        dj0.h();
        return dj0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = f21.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        jr8 jr8Var = this.g;
        if (jr8Var == null) {
            return 0L;
        }
        return ((ir8) jr8Var.b.a.get(0)).b;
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
