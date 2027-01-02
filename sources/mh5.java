// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mh5 implements e84 {
    public final /* synthetic */ byte a;
    public final vka b;
    public g84 c;
    public e84 d;
    public Pair e;
    public final e84 f;

    public mh5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new vka(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new zx5() : null;
                break;
            default:
                this.b = new vka(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new lh5();
                break;
        }
    }

    @Override // e84
    public final e84 a() {
        byte b = this.a;
        return this;
    }

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        byte b = this.a;
        e84 e84Var = this.b;
        e84 e84Var2 = this.f;
        switch (b) {
            case 0:
                e84 e84Var3 = this.d;
                if (e84Var3 == null) {
                    e84 e84Var4 = (lh5) e84Var2;
                    d7i.q(e84Var3 == null);
                    e84Var4.getClass();
                    if (e84Var4.c(f84Var)) {
                        e84Var = e84Var4;
                    }
                    this.d = e84Var;
                    ((ab3) f84Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        e84Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    e84 e84Var5 = this.d;
                    g84 g84Var = this.c;
                    g84Var.getClass();
                    e84Var5.f(g84Var);
                }
                break;
            default:
                e84 e84Var6 = this.d;
                if (e84Var6 == null) {
                    e84 e84Var7 = (zx5) e84Var2;
                    d7i.q(e84Var6 == null);
                    e84Var7.getClass();
                    if (e84Var7.c(f84Var)) {
                        e84Var = e84Var7;
                    }
                    this.d = e84Var;
                    ((ab3) f84Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        e84Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    e84 e84Var8 = this.d;
                    g84 g84Var2 = this.c;
                    g84Var2.getClass();
                    e84Var8.f(g84Var2);
                }
                break;
        }
        return this.d.b(f84Var, y21Var);
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        byte b = this.a;
        e84 e84Var = this.f;
        switch (b) {
            case 0:
                if (((lh5) e84Var) != null && tyh.a((ab3) f84Var, true)) {
                    return true;
                }
                ab3 ab3Var = (ab3) f84Var;
                ab3Var.f = 0;
                return tyh.a(ab3Var, false);
            default:
                zx5 zx5Var = (zx5) e84Var;
                if (zx5Var != null && zx5Var.c(f84Var)) {
                    return true;
                }
                ((ab3) f84Var).f = 0;
                return this.b.c(f84Var);
        }
    }

    @Override // e84
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                e84 e84Var = this.d;
                if (e84Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    e84Var.d(j, j2);
                    break;
                }
            default:
                e84 e84Var2 = this.d;
                if (e84Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    e84Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // e84
    public final List e() {
        byte b = this.a;
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        byte b = this.a;
        vka vkaVar = this.b;
        e84 e84Var = this.f;
        switch (b) {
            case 0:
                this.c = g84Var;
                if (((lh5) e84Var) == null) {
                    this.d = vkaVar;
                    vkaVar.f(g84Var);
                    break;
                }
                break;
            default:
                this.c = g84Var;
                if (((zx5) e84Var) == null) {
                    this.d = vkaVar;
                    vkaVar.f(g84Var);
                    break;
                }
                break;
        }
    }

    @Override // e84
    public final void release() {
        byte b = this.a;
        e84 e84Var = this.f;
        switch (b) {
            case 0:
                lh5 lh5Var = (lh5) e84Var;
                if (lh5Var != null) {
                    lh5Var.release();
                    break;
                }
                break;
            default:
                zx5 zx5Var = (zx5) e84Var;
                if (zx5Var != null) {
                    zx5Var.release();
                    break;
                }
                break;
        }
    }
}
