// default package

import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ao8 {
    public final apc a;
    public int b;
    public long c;
    public long d;
    public long e;
    public wq8 f;
    public vq8 g;
    public int h;

    public ao8(apc apcVar) {
        this.a = apcVar;
    }

    public final void a() {
        wq8 wq8Var = this.f;
        if (wq8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = wq8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vq8 vq8Var = (vq8) obj;
            String str = ((uq8) vq8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = vq8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = vq8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = i21.b();
        apc apcVar = this.a;
        if (b || apcVar.store_product == null) {
            return apcVar.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        vq8 vq8Var = this.g;
        return vq8Var == null ? "" : ((uq8) vq8Var.b.a.get(0)).c;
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
        if (i21.b() || this.a.store_product == null) {
            return vj0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        vj0.h();
        return vj0.f(g(), b(), 6, false);
    }

    public final String e() {
        if (i21.b() || this.a.store_product == null) {
            return vj0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        vj0.h();
        return vj0.f(h(), b(), 6, false);
    }

    public final String f() {
        if (i21.b() || this.a.store_product == null) {
            return vj0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        vj0.h();
        return vj0.f(i(), b(), 6, false);
    }

    public final long g() {
        boolean b = i21.b();
        apc apcVar = this.a;
        if (b || apcVar.store_product == null) {
            return apcVar.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        vq8 vq8Var = this.g;
        if (vq8Var == null) {
            return 0L;
        }
        return ((uq8) vq8Var.b.a.get(0)).b;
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
