// default package

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uh0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public uh0(dp2 dp2Var) {
        this.c = 0;
        Charset charset = b46.a;
        this.d = dp2Var;
        dp2Var.b = this;
    }

    public static void F(int i) {
        if ((i & 3) != 0) {
            throw new p46("Failed to parse the message.");
        }
    }

    public static void G(int i) {
        if ((i & 7) != 0) {
            throw new p46("Failed to parse the message.");
        }
    }

    public final void A(int i) {
        if (((dp2) this.d).b() != i) {
            throw p46.e();
        }
    }

    public final void B(int i) {
        if ((this.a & 7) != i) {
            throw p46.b();
        }
    }

    public final synchronized void C(int i) {
        boolean z = i < this.a;
        this.a = i;
        if (z) {
            E();
        }
    }

    public final boolean D() {
        int i;
        dp2 dp2Var = (dp2) this.d;
        if (dp2Var.c() || (i = this.a) == this.b) {
            return false;
        }
        return dp2Var.x(i);
    }

    public final synchronized void E() {
        int max = Math.max(0, ufe.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((gl[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized gl a() {
        gl glVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            gl[] glVarArr = (gl[]) this.d;
            int i3 = i2 - 1;
            this.c = i3;
            glVar = glVarArr[i3];
            glVar.getClass();
            ((gl[]) this.d)[this.c] = null;
        } else {
            gl glVar2 = new gl(0, new byte[65536]);
            gl[] glVarArr2 = (gl[]) this.d;
            if (i > glVarArr2.length) {
                this.d = (gl[]) Arrays.copyOf(glVarArr2, glVarArr2.length << 1);
            }
            glVar = glVar2;
        }
        return glVar;
    }

    public final vh0 b() {
        return ((vh0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((dp2) this.d).u();
            this.a = i;
        }
        return (i == 0 || i == this.b) ? ConnectionsManager.DEFAULT_DATACENTER_ID : i >>> 3;
    }

    public final byte[][] d(int i, int i2) {
        int i3 = this.b * i2;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, this.c * i);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = ((vh0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, cba cbaVar, af4 af4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            cbaVar.i(obj, this, af4Var);
            if (this.a == this.b) {
            } else {
                throw new p46("Failed to parse the message.");
            }
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, cba cbaVar, af4 af4Var) {
        dp2 dp2Var = (dp2) this.d;
        int v = dp2Var.v();
        if (dp2Var.a >= 100) {
            throw new p46("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int e = dp2Var.e(v);
        dp2Var.a++;
        cbaVar.i(obj, this, af4Var);
        dp2Var.a(0);
        dp2Var.a--;
        dp2Var.d(e);
    }

    public final void g(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                a46Var.add(Boolean.valueOf(dp2Var.f()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int b = dp2Var.b() + dp2Var.v();
        do {
            a46Var.add(Boolean.valueOf(dp2Var.f()));
        } while (dp2Var.b() < b);
        A(b);
    }

    public final j81 h() {
        B(2);
        return ((dp2) this.d).g();
    }

    public final void i(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        if ((this.a & 7) != 2) {
            throw p46.b();
        }
        do {
            a46Var.add(h());
            if (dp2Var.c()) {
                return;
            } else {
                u = dp2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void j(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                a46Var.add(Double.valueOf(dp2Var.h()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int v = dp2Var.v();
        G(v);
        int b = dp2Var.b() + v;
        do {
            a46Var.add(Double.valueOf(dp2Var.h()));
        } while (dp2Var.b() < b);
    }

    public final void k(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                a46Var.add(Integer.valueOf(dp2Var.i()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int b = dp2Var.b() + dp2Var.v();
        do {
            a46Var.add(Integer.valueOf(dp2Var.i()));
        } while (dp2Var.b() < b);
        A(b);
    }

    public final Object l(u8f u8fVar, Class cls, af4 af4Var) {
        dp2 dp2Var = (dp2) this.d;
        switch (u8fVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(dp2Var.h());
            case 1:
                B(5);
                return Float.valueOf(dp2Var.l());
            case 2:
                B(0);
                return Long.valueOf(dp2Var.n());
            case 3:
                B(0);
                return Long.valueOf(dp2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(dp2Var.m());
            case 5:
                B(1);
                return Long.valueOf(dp2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(dp2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(dp2Var.f());
            case 8:
                B(2);
                return dp2Var.t();
            case 9:
            default:
                no6.j("unsupported field type.");
                return null;
            case 10:
                B(2);
                cba a = cd9.c.a(cls);
                b45 a2 = a.a();
                f(a2, a, af4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(dp2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(dp2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(dp2Var.o());
            case 15:
                B(1);
                return Long.valueOf(dp2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(dp2Var.q());
            case 17:
                B(0);
                return Long.valueOf(dp2Var.r());
        }
    }

    public final void m(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = dp2Var.v();
            F(v);
            int b = dp2Var.b() + v;
            do {
                a46Var.add(Integer.valueOf(dp2Var.j()));
            } while (dp2Var.b() < b);
            return;
        }
        if (i != 5) {
            throw p46.b();
        }
        do {
            a46Var.add(Integer.valueOf(dp2Var.j()));
            if (dp2Var.c()) {
                return;
            } else {
                u = dp2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void n(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                a46Var.add(Long.valueOf(dp2Var.k()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int v = dp2Var.v();
        G(v);
        int b = dp2Var.b() + v;
        do {
            a46Var.add(Long.valueOf(dp2Var.k()));
        } while (dp2Var.b() < b);
    }

    public final void o(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = dp2Var.v();
            F(v);
            int b = dp2Var.b() + v;
            do {
                a46Var.add(Float.valueOf(dp2Var.l()));
            } while (dp2Var.b() < b);
            return;
        }
        if (i != 5) {
            throw p46.b();
        }
        do {
            a46Var.add(Float.valueOf(dp2Var.l()));
            if (dp2Var.c()) {
                return;
            } else {
                u = dp2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void p(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                a46Var.add(Integer.valueOf(dp2Var.m()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int b = dp2Var.b() + dp2Var.v();
        do {
            a46Var.add(Integer.valueOf(dp2Var.m()));
        } while (dp2Var.b() < b);
        A(b);
    }

    public final void q(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                a46Var.add(Long.valueOf(dp2Var.n()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int b = dp2Var.b() + dp2Var.v();
        do {
            a46Var.add(Long.valueOf(dp2Var.n()));
        } while (dp2Var.b() < b);
        A(b);
    }

    public final void r(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = dp2Var.v();
            F(v);
            int b = dp2Var.b() + v;
            do {
                a46Var.add(Integer.valueOf(dp2Var.o()));
            } while (dp2Var.b() < b);
            return;
        }
        if (i != 5) {
            throw p46.b();
        }
        do {
            a46Var.add(Integer.valueOf(dp2Var.o()));
            if (dp2Var.c()) {
                return;
            } else {
                u = dp2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void s(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                a46Var.add(Long.valueOf(dp2Var.p()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int v = dp2Var.v();
        G(v);
        int b = dp2Var.b() + v;
        do {
            a46Var.add(Long.valueOf(dp2Var.p()));
        } while (dp2Var.b() < b);
    }

    public final void t(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                a46Var.add(Integer.valueOf(dp2Var.q()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int b = dp2Var.b() + dp2Var.v();
        do {
            a46Var.add(Integer.valueOf(dp2Var.q()));
        } while (dp2Var.b() < b);
        A(b);
    }

    public final void u(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                a46Var.add(Long.valueOf(dp2Var.r()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int b = dp2Var.b() + dp2Var.v();
        do {
            a46Var.add(Long.valueOf(dp2Var.r()));
        } while (dp2Var.b() < b);
        A(b);
    }

    public final void v(a46 a46Var, boolean z) {
        String s;
        int u;
        dp2 dp2Var = (dp2) this.d;
        if ((this.a & 7) != 2) {
            throw p46.b();
        }
        do {
            if (z) {
                B(2);
                s = dp2Var.t();
            } else {
                B(2);
                s = dp2Var.s();
            }
            a46Var.add(s);
            if (dp2Var.c()) {
                return;
            } else {
                u = dp2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void w(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                a46Var.add(Integer.valueOf(dp2Var.v()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int b = dp2Var.b() + dp2Var.v();
        do {
            a46Var.add(Integer.valueOf(dp2Var.v()));
        } while (dp2Var.b() < b);
        A(b);
    }

    public final void x(a46 a46Var) {
        int u;
        dp2 dp2Var = (dp2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                a46Var.add(Long.valueOf(dp2Var.w()));
                if (dp2Var.c()) {
                    return;
                } else {
                    u = dp2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw p46.b();
        }
        int b = dp2Var.b() + dp2Var.v();
        do {
            a46Var.add(Long.valueOf(dp2Var.w()));
        } while (dp2Var.b() < b);
        A(b);
    }

    public final synchronized void y(gl glVar) {
        gl[] glVarArr = (gl[]) this.d;
        int i = this.c;
        this.c = i + 1;
        glVarArr[i] = glVar;
        this.b--;
    }

    public final synchronized void z(k11 k11Var) {
        while (k11Var != null) {
            gl[] glVarArr = (gl[]) this.d;
            int i = this.c;
            this.c = i + 1;
            gl glVar = (gl) k11Var.c;
            glVar.getClass();
            glVarArr[i] = glVar;
            this.b--;
            k11Var = (k11) k11Var.d;
            if (k11Var == null || ((gl) k11Var.c) == null) {
                k11Var = null;
            }
        }
    }

    public uh0() {
        this.c = 0;
        this.d = new gl[100];
    }
}
