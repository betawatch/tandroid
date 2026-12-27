// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dz3 implements z14 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public dz3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new z5e[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // z14
    public final void a(te8 te8Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (te8Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (te8Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (te8Var.a() == 0) {
                            z = false;
                        } else {
                            if (te8Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = te8Var.b;
                    int a = te8Var.a();
                    for (z5e z5eVar : (z5e[]) this.g) {
                        te8Var.N(i);
                        z5eVar.e(a, te8Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                te8 te8Var2 = (te8) this.f;
                ((z5e) this.g).getClass();
                if (this.b) {
                    int a2 = te8Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(te8Var.a, te8Var.b, te8Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            te8Var2.N(0);
                            if (73 != te8Var2.A() || 68 != te8Var2.A() || 51 != te8Var2.A()) {
                                rmf.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                te8Var2.O(3);
                                this.d = te8Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((z5e) this.g).e(min2, te8Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // z14
    public final void c() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
        }
    }

    @Override // z14
    public final void d() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    i4h.q(this.c != -9223372036854775807L);
                    for (z5e z5eVar : (z5e[]) this.g) {
                        z5eVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((z5e) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    i4h.q(this.c != -9223372036854775807L);
                    ((z5e) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // z14
    public final void e() {
        byte b = this.a;
    }

    @Override // z14
    public final void f(int i, long j) {
        int i2 = i & 4;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    @Override // z14
    public final void g(of4 of4Var, vae vaeVar) {
        switch (this.a) {
            case 0:
                z5e[] z5eVarArr = (z5e[]) this.g;
                for (int i = 0; i < z5eVarArr.length; i++) {
                    uae uaeVar = (uae) ((List) this.f).get(i);
                    vaeVar.a();
                    vaeVar.b();
                    z5e E0 = of4Var.E0(vaeVar.d, 3);
                    bx4 bx4Var = new bx4();
                    vaeVar.b();
                    bx4Var.a = vaeVar.e;
                    bx4Var.r = vt7.n("video/mp2t");
                    bx4Var.s = vt7.n("application/dvbsubs");
                    bx4Var.v = Collections.singletonList(uaeVar.b);
                    bx4Var.d = uaeVar.a;
                    ayb.t(bx4Var, E0);
                    z5eVarArr[i] = E0;
                }
                break;
            default:
                vaeVar.a();
                vaeVar.b();
                z5e E02 = of4Var.E0(vaeVar.d, 5);
                this.g = E02;
                bx4 bx4Var2 = new bx4();
                vaeVar.b();
                bx4Var2.a = vaeVar.e;
                bx4Var2.r = vt7.n("video/mp2t");
                bx4Var2.s = vt7.n("application/id3");
                ayb.t(bx4Var2, E02);
                break;
        }
    }

    private final void b() {
    }

    private final void h() {
    }

    public dz3() {
        this.a = (byte) 1;
        this.f = new te8(10);
        this.c = -9223372036854775807L;
    }
}
