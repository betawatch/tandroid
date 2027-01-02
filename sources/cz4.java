// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cz4 {
    public final TLRPC.TL_premiumGiftOption a;
    public final zoc b;
    public final zoc c;
    public int d;
    public long e;
    public long f;
    public wq8 g;

    public cz4(zoc zocVar, zoc zocVar2) {
        this.a = null;
        this.b = zocVar;
        this.c = qm8.B(zocVar2) ? zocVar2 : null;
    }

    public final String a() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption == null) {
            zoc zocVar = this.b;
            if (zocVar != null && (i21.b() || zocVar.store_product == null)) {
                return zocVar.currency;
            }
        } else if (i21.b() || tL_premiumGiftOption.store_product == null) {
            return tL_premiumGiftOption.currency;
        }
        wq8 wq8Var = this.g;
        return wq8Var == null ? "" : wq8Var.a().c;
    }

    public final int b() {
        if (this.d == 0) {
            if (f() == 0) {
                return 0;
            }
            if (this.f != 0) {
                int f = (int) ((1.0d - (f() / this.f)) * 100.0d);
                this.d = f;
                if (f == 0) {
                    this.d = -1;
                }
            }
        }
        return this.d;
    }

    public final String c() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption;
        zoc zocVar;
        if (i21.b() || (((tL_premiumGiftOption = this.a) != null && tL_premiumGiftOption.store_product == null) || ((zocVar = this.b) != null && zocVar.store_product == null))) {
            return vj0.h().e(e(), a());
        }
        if (this.g == null) {
            return "";
        }
        vj0.h();
        return vj0.f(e(), a(), 6, false);
    }

    public final int d() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            return tL_premiumGiftOption.months;
        }
        zoc zocVar = this.b;
        if (zocVar != null) {
            return zocVar.months;
        }
        return 1;
    }

    public final long e() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption == null) {
            zoc zocVar = this.b;
            if (zocVar != null && (i21.b() || zocVar.store_product == null)) {
                return zocVar.amount;
            }
        } else if (i21.b() || tL_premiumGiftOption.store_product == null) {
            return tL_premiumGiftOption.amount;
        }
        wq8 wq8Var = this.g;
        if (wq8Var == null) {
            return 0L;
        }
        return wq8Var.a().b;
    }

    public final long f() {
        if (this.e == 0) {
            long e = e();
            if (e != 0) {
                this.e = e / d();
            }
        }
        return this.e;
    }

    public final long g() {
        zoc zocVar = this.c;
        if (zocVar != null) {
            return zocVar.amount;
        }
        return 0L;
    }

    public final String h() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            return tL_premiumGiftOption.store_product;
        }
        zoc zocVar = this.b;
        if (zocVar != null) {
            return zocVar.store_product;
        }
        return null;
    }

    public cz4(TLRPC.TL_premiumGiftOption tL_premiumGiftOption) {
        this.a = tL_premiumGiftOption;
        this.b = null;
        this.c = null;
    }
}
