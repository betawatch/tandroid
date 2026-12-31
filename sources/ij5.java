// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ij5 implements w94 {
    public final /* synthetic */ byte a;
    public final spa b;
    public y94 c;
    public w94 d;
    public Pair e;
    public final w94 f;

    public ij5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new spa(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new b06() : null;
                break;
            default:
                this.b = new spa(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new hj5();
                break;
        }
    }

    @Override // w94
    public final w94 a() {
        byte b = this.a;
        return this;
    }

    @Override // w94
    public final int b(x94 x94Var, d31 d31Var) {
        byte b = this.a;
        w94 w94Var = this.b;
        w94 w94Var2 = this.f;
        switch (b) {
            case 0:
                w94 w94Var3 = this.d;
                if (w94Var3 == null) {
                    w94 w94Var4 = (hj5) w94Var2;
                    a7i.q(w94Var3 == null);
                    w94Var4.getClass();
                    if (w94Var4.c(x94Var)) {
                        w94Var = w94Var4;
                    }
                    this.d = w94Var;
                    ((ec3) x94Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        w94Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    w94 w94Var5 = this.d;
                    y94 y94Var = this.c;
                    y94Var.getClass();
                    w94Var5.f(y94Var);
                }
                break;
            default:
                w94 w94Var6 = this.d;
                if (w94Var6 == null) {
                    w94 w94Var7 = (b06) w94Var2;
                    a7i.q(w94Var6 == null);
                    w94Var7.getClass();
                    if (w94Var7.c(x94Var)) {
                        w94Var = w94Var7;
                    }
                    this.d = w94Var;
                    ((ec3) x94Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        w94Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    w94 w94Var8 = this.d;
                    y94 y94Var2 = this.c;
                    y94Var2.getClass();
                    w94Var8.f(y94Var2);
                }
                break;
        }
        return this.d.b(x94Var, d31Var);
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        byte b = this.a;
        w94 w94Var = this.f;
        switch (b) {
            case 0:
                if (((hj5) w94Var) != null && wyh.a((ec3) x94Var, true)) {
                    return true;
                }
                ec3 ec3Var = (ec3) x94Var;
                ec3Var.f = 0;
                return wyh.a(ec3Var, false);
            default:
                b06 b06Var = (b06) w94Var;
                if (b06Var != null && b06Var.c(x94Var)) {
                    return true;
                }
                ((ec3) x94Var).f = 0;
                return this.b.c(x94Var);
        }
    }

    @Override // w94
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                w94 w94Var = this.d;
                if (w94Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    w94Var.d(j, j2);
                    break;
                }
            default:
                w94 w94Var2 = this.d;
                if (w94Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    w94Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // w94
    public final List e() {
        byte b = this.a;
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        byte b = this.a;
        spa spaVar = this.b;
        w94 w94Var = this.f;
        switch (b) {
            case 0:
                this.c = y94Var;
                if (((hj5) w94Var) == null) {
                    this.d = spaVar;
                    spaVar.f(y94Var);
                    break;
                }
                break;
            default:
                this.c = y94Var;
                if (((b06) w94Var) == null) {
                    this.d = spaVar;
                    spaVar.f(y94Var);
                    break;
                }
                break;
        }
    }

    @Override // w94
    public final void release() {
        byte b = this.a;
        w94 w94Var = this.f;
        switch (b) {
            case 0:
                hj5 hj5Var = (hj5) w94Var;
                if (hj5Var != null) {
                    hj5Var.release();
                    break;
                }
                break;
            default:
                b06 b06Var = (b06) w94Var;
                if (b06Var != null) {
                    b06Var.release();
                    break;
                }
                break;
        }
    }
}
