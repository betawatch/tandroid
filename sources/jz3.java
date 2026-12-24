// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jz3 implements e24 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public jz3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new vmc[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // e24
    public final void a(ye8 ye8Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (ye8Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (ye8Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (ye8Var.a() == 0) {
                            z = false;
                        } else {
                            if (ye8Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = ye8Var.b;
                    int a = ye8Var.a();
                    for (vmc vmcVar : (vmc[]) this.g) {
                        ye8Var.N(i);
                        vmcVar.e(a, ye8Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                ye8 ye8Var2 = (ye8) this.f;
                ((vmc) this.g).getClass();
                if (this.b) {
                    int a2 = ye8Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(ye8Var.a, ye8Var.b, ye8Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            ye8Var2.N(0);
                            if (73 != ye8Var2.A() || 68 != ye8Var2.A() || 51 != ye8Var2.A()) {
                                j3e.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                ye8Var2.O(3);
                                this.d = ye8Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((vmc) this.g).e(min2, ye8Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // e24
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

    @Override // e24
    public final void d() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    alf.q(this.c != -9223372036854775807L);
                    for (vmc vmcVar : (vmc[]) this.g) {
                        vmcVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((vmc) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    alf.q(this.c != -9223372036854775807L);
                    ((vmc) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // e24
    public final void e() {
        byte b = this.a;
    }

    @Override // e24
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

    @Override // e24
    public final void g(vf4 vf4Var, rrc rrcVar) {
        switch (this.a) {
            case 0:
                vmc[] vmcVarArr = (vmc[]) this.g;
                for (int i = 0; i < vmcVarArr.length; i++) {
                    qrc qrcVar = (qrc) ((List) this.f).get(i);
                    rrcVar.a();
                    rrcVar.b();
                    vmc n1 = vf4Var.n1(rrcVar.d, 3);
                    hx4 hx4Var = new hx4();
                    rrcVar.b();
                    hx4Var.a = rrcVar.e;
                    hx4Var.r = zt7.n("video/mp2t");
                    hx4Var.s = zt7.n("application/dvbsubs");
                    hx4Var.v = Collections.singletonList(qrcVar.b);
                    hx4Var.d = qrcVar.a;
                    xyb.t(hx4Var, n1);
                    vmcVarArr[i] = n1;
                }
                break;
            default:
                rrcVar.a();
                rrcVar.b();
                vmc n12 = vf4Var.n1(rrcVar.d, 5);
                this.g = n12;
                hx4 hx4Var2 = new hx4();
                rrcVar.b();
                hx4Var2.a = rrcVar.e;
                hx4Var2.r = zt7.n("video/mp2t");
                hx4Var2.s = zt7.n("application/id3");
                xyb.t(hx4Var2, n12);
                break;
        }
    }

    private final void b() {
    }

    private final void h() {
    }

    public jz3() {
        this.a = (byte) 1;
        this.f = new ye8(10);
        this.c = -9223372036854775807L;
    }
}
