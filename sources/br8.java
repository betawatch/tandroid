// default package

import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class br8 {
    public final rpc a;
    public int b;
    public long c;
    public long d;
    public long e;
    public zt8 f;
    public yt8 g;
    public int h;

    public br8(rpc rpcVar) {
        this.a = rpcVar;
    }

    public final void a() {
        zt8 zt8Var = this.f;
        if (zt8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = zt8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yt8 yt8Var = (yt8) obj;
            String str = ((xt8) yt8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = yt8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = yt8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = n21.b();
        rpc rpcVar = this.a;
        if (b || rpcVar.store_product == null) {
            return rpcVar.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        yt8 yt8Var = this.g;
        return yt8Var == null ? "" : ((xt8) yt8Var.b.a.get(0)).c;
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
        if (n21.b() || this.a.store_product == null) {
            return wj0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        wj0.h();
        return wj0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (n21.b() || this.a.store_product == null) {
            return wj0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        wj0.h();
        return wj0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (n21.b() || this.a.store_product == null) {
            return wj0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        wj0.h();
        return wj0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = n21.b();
        rpc rpcVar = this.a;
        if (b || rpcVar.store_product == null) {
            return rpcVar.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        yt8 yt8Var = this.g;
        if (yt8Var == null) {
            return 0L;
        }
        return ((xt8) yt8Var.b.a.get(0)).b;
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
