// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lu8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public ox8 f;
    public nx8 g;
    public int h;

    public lu8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        ox8 ox8Var = this.f;
        if (ox8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = ox8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nx8 nx8Var = (nx8) obj;
            String str = ((mx8) nx8Var.b.b.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = nx8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = nx8Var;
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
        nx8 nx8Var = this.g;
        return nx8Var == null ? "" : ((mx8) nx8Var.b.b.get(0)).c;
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
        nx8 nx8Var = this.g;
        if (nx8Var == null) {
            return 0L;
        }
        return ((mx8) nx8Var.b.b.get(0)).b;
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
