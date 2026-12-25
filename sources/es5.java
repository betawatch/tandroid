// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class es5 implements rf4 {
    public final /* synthetic */ byte a;
    public final y4b b;
    public tf4 c;
    public rf4 d;
    public Pair e;
    public final rf4 f;

    public es5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new y4b(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new n96() : null;
                break;
            default:
                this.b = new y4b(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new ds5();
                break;
        }
    }

    @Override // rf4
    public final rf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // rf4
    public final int b(sf4 sf4Var, u41 u41Var) {
        byte b = this.a;
        rf4 rf4Var = this.b;
        rf4 rf4Var2 = this.f;
        switch (b) {
            case 0:
                rf4 rf4Var3 = this.d;
                if (rf4Var3 == null) {
                    rf4 rf4Var4 = (ds5) rf4Var2;
                    tjf.q(rf4Var3 == null);
                    rf4Var4.getClass();
                    if (rf4Var4.c(sf4Var)) {
                        rf4Var = rf4Var4;
                    }
                    this.d = rf4Var;
                    ((vg3) sf4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        rf4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    rf4 rf4Var5 = this.d;
                    tf4 tf4Var = this.c;
                    tf4Var.getClass();
                    rf4Var5.f(tf4Var);
                }
                break;
            default:
                rf4 rf4Var6 = this.d;
                if (rf4Var6 == null) {
                    rf4 rf4Var7 = (n96) rf4Var2;
                    tjf.q(rf4Var6 == null);
                    rf4Var7.getClass();
                    if (rf4Var7.c(sf4Var)) {
                        rf4Var = rf4Var7;
                    }
                    this.d = rf4Var;
                    ((vg3) sf4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        rf4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    rf4 rf4Var8 = this.d;
                    tf4 tf4Var2 = this.c;
                    tf4Var2.getClass();
                    rf4Var8.f(tf4Var2);
                }
                break;
        }
        return this.d.b(sf4Var, u41Var);
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        byte b = this.a;
        rf4 rf4Var = this.f;
        switch (b) {
            case 0:
                if (((ds5) rf4Var) != null && sbf.a((vg3) sf4Var, true)) {
                    return true;
                }
                vg3 vg3Var = (vg3) sf4Var;
                vg3Var.f = 0;
                return sbf.a(vg3Var, false);
            default:
                n96 n96Var = (n96) rf4Var;
                if (n96Var != null && n96Var.c(sf4Var)) {
                    return true;
                }
                ((vg3) sf4Var).f = 0;
                return this.b.c(sf4Var);
        }
    }

    @Override // rf4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                rf4 rf4Var = this.d;
                if (rf4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    rf4Var.d(j, j2);
                    break;
                }
            default:
                rf4 rf4Var2 = this.d;
                if (rf4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    rf4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // rf4
    public final List e() {
        byte b = this.a;
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        byte b = this.a;
        y4b y4bVar = this.b;
        rf4 rf4Var = this.f;
        switch (b) {
            case 0:
                this.c = tf4Var;
                if (((ds5) rf4Var) == null) {
                    this.d = y4bVar;
                    y4bVar.f(tf4Var);
                    break;
                }
                break;
            default:
                this.c = tf4Var;
                if (((n96) rf4Var) == null) {
                    this.d = y4bVar;
                    y4bVar.f(tf4Var);
                    break;
                }
                break;
        }
    }

    @Override // rf4
    public final void release() {
        byte b = this.a;
        rf4 rf4Var = this.f;
        switch (b) {
            case 0:
                ds5 ds5Var = (ds5) rf4Var;
                if (ds5Var != null) {
                    ds5Var.release();
                    break;
                }
                break;
            default:
                n96 n96Var = (n96) rf4Var;
                if (n96Var != null) {
                    n96Var.release();
                    break;
                }
                break;
        }
    }
}
