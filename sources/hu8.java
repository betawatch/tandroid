// default package

import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hu8 {
    public final dkc a;
    public int b;
    public long c;
    public long d;
    public long e;
    public ix8 f;
    public hx8 g;
    public int h;

    public hu8(dkc dkcVar) {
        this.a = dkcVar;
    }

    public final void a() {
        ix8 ix8Var = this.f;
        if (ix8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = ix8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hx8 hx8Var = (hx8) obj;
            String str = ((gx8) hx8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = hx8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = hx8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = y21.b();
        dkc dkcVar = this.a;
        if (b || dkcVar.store_product == null) {
            return dkcVar.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        hx8 hx8Var = this.g;
        return hx8Var == null ? "" : ((gx8) hx8Var.b.a.get(0)).c;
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
        if (y21.b() || this.a.store_product == null) {
            return ck0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        ck0.h();
        return ck0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (y21.b() || this.a.store_product == null) {
            return ck0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        ck0.h();
        return ck0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (y21.b() || this.a.store_product == null) {
            return ck0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        ck0.h();
        return ck0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = y21.b();
        dkc dkcVar = this.a;
        if (b || dkcVar.store_product == null) {
            return dkcVar.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        hx8 hx8Var = this.g;
        if (hx8Var == null) {
            return 0L;
        }
        return ((gx8) hx8Var.b.a.get(0)).b;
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
