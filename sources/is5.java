// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class is5 implements tf4 {
    public final /* synthetic */ byte a;
    public final x5b b;
    public vf4 c;
    public tf4 d;
    public Pair e;
    public final tf4 f;

    public is5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new x5b(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new q96() : null;
                break;
            default:
                this.b = new x5b(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new hs5();
                break;
        }
    }

    @Override // tf4
    public final tf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // tf4
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte b = this.a;
        tf4 tf4Var = this.b;
        tf4 tf4Var2 = this.f;
        switch (b) {
            case 0:
                tf4 tf4Var3 = this.d;
                if (tf4Var3 == null) {
                    tf4 tf4Var4 = (hs5) tf4Var2;
                    alf.q(tf4Var3 == null);
                    tf4Var4.getClass();
                    if (tf4Var4.c(uf4Var)) {
                        tf4Var = tf4Var4;
                    }
                    this.d = tf4Var;
                    ((xg3) uf4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        tf4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    tf4 tf4Var5 = this.d;
                    vf4 vf4Var = this.c;
                    vf4Var.getClass();
                    tf4Var5.f(vf4Var);
                }
                break;
            default:
                tf4 tf4Var6 = this.d;
                if (tf4Var6 == null) {
                    tf4 tf4Var7 = (q96) tf4Var2;
                    alf.q(tf4Var6 == null);
                    tf4Var7.getClass();
                    if (tf4Var7.c(uf4Var)) {
                        tf4Var = tf4Var7;
                    }
                    this.d = tf4Var;
                    ((xg3) uf4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        tf4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    tf4 tf4Var8 = this.d;
                    vf4 vf4Var2 = this.c;
                    vf4Var2.getClass();
                    tf4Var8.f(vf4Var2);
                }
                break;
        }
        return this.d.b(uf4Var, w41Var);
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        byte b = this.a;
        tf4 tf4Var = this.f;
        switch (b) {
            case 0:
                if (((hs5) tf4Var) != null && ucf.a((xg3) uf4Var, true)) {
                    return true;
                }
                xg3 xg3Var = (xg3) uf4Var;
                xg3Var.f = 0;
                return ucf.a(xg3Var, false);
            default:
                q96 q96Var = (q96) tf4Var;
                if (q96Var != null && q96Var.c(uf4Var)) {
                    return true;
                }
                ((xg3) uf4Var).f = 0;
                return this.b.c(uf4Var);
        }
    }

    @Override // tf4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                tf4 tf4Var = this.d;
                if (tf4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    tf4Var.d(j, j2);
                    break;
                }
            default:
                tf4 tf4Var2 = this.d;
                if (tf4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    tf4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // tf4
    public final List e() {
        byte b = this.a;
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        byte b = this.a;
        x5b x5bVar = this.b;
        tf4 tf4Var = this.f;
        switch (b) {
            case 0:
                this.c = vf4Var;
                if (((hs5) tf4Var) == null) {
                    this.d = x5bVar;
                    x5bVar.f(vf4Var);
                    break;
                }
                break;
            default:
                this.c = vf4Var;
                if (((q96) tf4Var) == null) {
                    this.d = x5bVar;
                    x5bVar.f(vf4Var);
                    break;
                }
                break;
        }
    }

    @Override // tf4
    public final void release() {
        byte b = this.a;
        tf4 tf4Var = this.f;
        switch (b) {
            case 0:
                hs5 hs5Var = (hs5) tf4Var;
                if (hs5Var != null) {
                    hs5Var.release();
                    break;
                }
                break;
            default:
                q96 q96Var = (q96) tf4Var;
                if (q96Var != null) {
                    q96Var.release();
                    break;
                }
                break;
        }
    }
}
