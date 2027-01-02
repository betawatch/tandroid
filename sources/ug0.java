// default package

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ug0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public ug0(hk2 hk2Var) {
        this.c = 0;
        Charset charset = ht5.a;
        this.d = hk2Var;
        hk2Var.b = this;
    }

    public static void F(int i) {
        if ((i & 3) != 0) {
            throw new tt5("Failed to parse the message.");
        }
    }

    public static void G(int i) {
        if ((i & 7) != 0) {
            throw new tt5("Failed to parse the message.");
        }
    }

    public final void A(int i) {
        if (((hk2) this.d).b() != i) {
            throw tt5.e();
        }
    }

    public final void B(int i) {
        if ((this.a & 7) != i) {
            throw tt5.b();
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
        hk2 hk2Var = (hk2) this.d;
        if (hk2Var.c() || (i = this.a) == this.b) {
            return false;
        }
        return hk2Var.x(i);
    }

    public final synchronized void E() {
        int max = Math.max(0, ojf.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((vk[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized vk a() {
        vk vkVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            vk[] vkVarArr = (vk[]) this.d;
            int i3 = i2 - 1;
            this.c = i3;
            vkVar = vkVarArr[i3];
            vkVar.getClass();
            ((vk[]) this.d)[this.c] = null;
        } else {
            vk vkVar2 = new vk(0, new byte[65536]);
            vk[] vkVarArr2 = (vk[]) this.d;
            if (i > vkVarArr2.length) {
                this.d = (vk[]) Arrays.copyOf(vkVarArr2, vkVarArr2.length << 1);
            }
            vkVar = vkVar2;
        }
        return vkVar;
    }

    public final vg0 b() {
        return ((vg0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((hk2) this.d).u();
            this.a = i;
        }
        return (i == 0 || i == this.b) ? ConnectionsManager.DEFAULT_DATACENTER_ID : i >>> 3;
    }

    public final byte[][] d(int i, int i2) {
        int i3 = this.b * i2;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, this.c * i);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = ((vg0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, yt9 yt9Var, u74 u74Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            yt9Var.i(obj, this, u74Var);
            if (this.a == this.b) {
            } else {
                throw new tt5("Failed to parse the message.");
            }
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, yt9 yt9Var, u74 u74Var) {
        hk2 hk2Var = (hk2) this.d;
        int v = hk2Var.v();
        if (hk2Var.a >= 100) {
            throw new tt5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int e = hk2Var.e(v);
        hk2Var.a++;
        yt9Var.i(obj, this, u74Var);
        hk2Var.a(0);
        hk2Var.a--;
        hk2Var.d(e);
    }

    public final void g(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                gt5Var.add(Boolean.valueOf(hk2Var.f()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int b = hk2Var.b() + hk2Var.v();
        do {
            gt5Var.add(Boolean.valueOf(hk2Var.f()));
        } while (hk2Var.b() < b);
        A(b);
    }

    public final p61 h() {
        B(2);
        return ((hk2) this.d).g();
    }

    public final void i(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        if ((this.a & 7) != 2) {
            throw tt5.b();
        }
        do {
            gt5Var.add(h());
            if (hk2Var.c()) {
                return;
            } else {
                u = hk2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void j(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                gt5Var.add(Double.valueOf(hk2Var.h()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int v = hk2Var.v();
        G(v);
        int b = hk2Var.b() + v;
        do {
            gt5Var.add(Double.valueOf(hk2Var.h()));
        } while (hk2Var.b() < b);
    }

    public final void k(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                gt5Var.add(Integer.valueOf(hk2Var.i()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int b = hk2Var.b() + hk2Var.v();
        do {
            gt5Var.add(Integer.valueOf(hk2Var.i()));
        } while (hk2Var.b() < b);
        A(b);
    }

    public final Object l(acg acgVar, Class cls, u74 u74Var) {
        hk2 hk2Var = (hk2) this.d;
        switch (acgVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(hk2Var.h());
            case 1:
                B(5);
                return Float.valueOf(hk2Var.l());
            case 2:
                B(0);
                return Long.valueOf(hk2Var.n());
            case 3:
                B(0);
                return Long.valueOf(hk2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(hk2Var.m());
            case 5:
                B(1);
                return Long.valueOf(hk2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(hk2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(hk2Var.f());
            case 8:
                B(2);
                return hk2Var.t();
            case 9:
            default:
                ld6.l("unsupported field type.");
                return null;
            case 10:
                B(2);
                yt9 a = hy8.c.a(cls);
                sv4 a2 = a.a();
                f(a2, a, u74Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(hk2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(hk2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(hk2Var.o());
            case 15:
                B(1);
                return Long.valueOf(hk2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(hk2Var.q());
            case 17:
                B(0);
                return Long.valueOf(hk2Var.r());
        }
    }

    public final void m(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = hk2Var.v();
            F(v);
            int b = hk2Var.b() + v;
            do {
                gt5Var.add(Integer.valueOf(hk2Var.j()));
            } while (hk2Var.b() < b);
            return;
        }
        if (i != 5) {
            throw tt5.b();
        }
        do {
            gt5Var.add(Integer.valueOf(hk2Var.j()));
            if (hk2Var.c()) {
                return;
            } else {
                u = hk2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void n(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                gt5Var.add(Long.valueOf(hk2Var.k()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int v = hk2Var.v();
        G(v);
        int b = hk2Var.b() + v;
        do {
            gt5Var.add(Long.valueOf(hk2Var.k()));
        } while (hk2Var.b() < b);
    }

    public final void o(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = hk2Var.v();
            F(v);
            int b = hk2Var.b() + v;
            do {
                gt5Var.add(Float.valueOf(hk2Var.l()));
            } while (hk2Var.b() < b);
            return;
        }
        if (i != 5) {
            throw tt5.b();
        }
        do {
            gt5Var.add(Float.valueOf(hk2Var.l()));
            if (hk2Var.c()) {
                return;
            } else {
                u = hk2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void p(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                gt5Var.add(Integer.valueOf(hk2Var.m()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int b = hk2Var.b() + hk2Var.v();
        do {
            gt5Var.add(Integer.valueOf(hk2Var.m()));
        } while (hk2Var.b() < b);
        A(b);
    }

    public final void q(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                gt5Var.add(Long.valueOf(hk2Var.n()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int b = hk2Var.b() + hk2Var.v();
        do {
            gt5Var.add(Long.valueOf(hk2Var.n()));
        } while (hk2Var.b() < b);
        A(b);
    }

    public final void r(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = hk2Var.v();
            F(v);
            int b = hk2Var.b() + v;
            do {
                gt5Var.add(Integer.valueOf(hk2Var.o()));
            } while (hk2Var.b() < b);
            return;
        }
        if (i != 5) {
            throw tt5.b();
        }
        do {
            gt5Var.add(Integer.valueOf(hk2Var.o()));
            if (hk2Var.c()) {
                return;
            } else {
                u = hk2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void s(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                gt5Var.add(Long.valueOf(hk2Var.p()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int v = hk2Var.v();
        G(v);
        int b = hk2Var.b() + v;
        do {
            gt5Var.add(Long.valueOf(hk2Var.p()));
        } while (hk2Var.b() < b);
    }

    public final void t(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                gt5Var.add(Integer.valueOf(hk2Var.q()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int b = hk2Var.b() + hk2Var.v();
        do {
            gt5Var.add(Integer.valueOf(hk2Var.q()));
        } while (hk2Var.b() < b);
        A(b);
    }

    public final void u(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                gt5Var.add(Long.valueOf(hk2Var.r()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int b = hk2Var.b() + hk2Var.v();
        do {
            gt5Var.add(Long.valueOf(hk2Var.r()));
        } while (hk2Var.b() < b);
        A(b);
    }

    public final void v(gt5 gt5Var, boolean z) {
        String s;
        int u;
        hk2 hk2Var = (hk2) this.d;
        if ((this.a & 7) != 2) {
            throw tt5.b();
        }
        do {
            if (z) {
                B(2);
                s = hk2Var.t();
            } else {
                B(2);
                s = hk2Var.s();
            }
            gt5Var.add(s);
            if (hk2Var.c()) {
                return;
            } else {
                u = hk2Var.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public final void w(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                gt5Var.add(Integer.valueOf(hk2Var.v()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int b = hk2Var.b() + hk2Var.v();
        do {
            gt5Var.add(Integer.valueOf(hk2Var.v()));
        } while (hk2Var.b() < b);
        A(b);
    }

    public final void x(gt5 gt5Var) {
        int u;
        hk2 hk2Var = (hk2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                gt5Var.add(Long.valueOf(hk2Var.w()));
                if (hk2Var.c()) {
                    return;
                } else {
                    u = hk2Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw tt5.b();
        }
        int b = hk2Var.b() + hk2Var.v();
        do {
            gt5Var.add(Long.valueOf(hk2Var.w()));
        } while (hk2Var.b() < b);
        A(b);
    }

    public final synchronized void y(vk vkVar) {
        vk[] vkVarArr = (vk[]) this.d;
        int i = this.c;
        this.c = i + 1;
        vkVarArr[i] = vkVar;
        this.b--;
    }

    public final synchronized void z(tz0 tz0Var) {
        while (tz0Var != null) {
            vk[] vkVarArr = (vk[]) this.d;
            int i = this.c;
            this.c = i + 1;
            vk vkVar = (vk) tz0Var.c;
            vkVar.getClass();
            vkVarArr[i] = vkVar;
            this.b--;
            tz0Var = (tz0) tz0Var.d;
            if (tz0Var == null || ((vk) tz0Var.c) == null) {
                tz0Var = null;
            }
        }
    }

    public ug0() {
        this.c = 0;
        this.d = new vk[100];
    }
}
