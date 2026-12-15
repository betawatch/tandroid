// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ru8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public ux8 f;
    public tx8 g;
    public int h;

    public ru8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        ux8 ux8Var = this.f;
        if (ux8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = ux8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tx8 tx8Var = (tx8) obj;
            String str = ((sx8) tx8Var.b.b.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = tx8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = tx8Var;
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
        tx8 tx8Var = this.g;
        return tx8Var == null ? "" : ((sx8) tx8Var.b.b.get(0)).c;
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
        tx8 tx8Var = this.g;
        if (tx8Var == null) {
            return 0L;
        }
        return ((sx8) tx8Var.b.b.get(0)).b;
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
