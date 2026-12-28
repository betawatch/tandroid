// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cw3 implements yy3 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public cw3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new axe[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // yy3
    public final void e(z68 z68Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (z68Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (z68Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (z68Var.a() == 0) {
                            z = false;
                        } else {
                            if (z68Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = z68Var.b;
                    int a = z68Var.a();
                    for (axe axeVar : (axe[]) this.g) {
                        z68Var.N(i);
                        axeVar.e(a, z68Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                z68 z68Var2 = (z68) this.f;
                ((axe) this.g).getClass();
                if (this.b) {
                    int a2 = z68Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(z68Var.a, z68Var.b, z68Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            z68Var2.N(0);
                            if (73 != z68Var2.A() || 68 != z68Var2.A() || 51 != z68Var2.A()) {
                                cdg.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                z68Var2.O(3);
                                this.d = z68Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((axe) this.g).e(min2, z68Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // yy3
    public final void g() {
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

    @Override // yy3
    public final void h() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    evh.q(this.c != -9223372036854775807L);
                    for (axe axeVar : (axe[]) this.g) {
                        axeVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((axe) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    evh.q(this.c != -9223372036854775807L);
                    ((axe) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // yy3
    public final void i() {
        byte b = this.a;
    }

    @Override // yy3
    public final void j(int i, long j) {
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

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        switch (this.a) {
            case 0:
                axe[] axeVarArr = (axe[]) this.g;
                for (int i = 0; i < axeVarArr.length; i++) {
                    n1f n1fVar = (n1f) ((List) this.f).get(i);
                    o1fVar.a();
                    o1fVar.b();
                    axe X0 = yb4Var.X0(o1fVar.d, 3);
                    ct4 ct4Var = new ct4();
                    o1fVar.b();
                    ct4Var.a = o1fVar.e;
                    ct4Var.r = sm7.n("video/mp2t");
                    ct4Var.s = sm7.n("application/dvbsubs");
                    ct4Var.v = Collections.singletonList(n1fVar.b);
                    ct4Var.d = n1fVar.a;
                    emb.u(ct4Var, X0);
                    axeVarArr[i] = X0;
                }
                break;
            default:
                o1fVar.a();
                o1fVar.b();
                axe X02 = yb4Var.X0(o1fVar.d, 5);
                this.g = X02;
                ct4 ct4Var2 = new ct4();
                o1fVar.b();
                ct4Var2.a = o1fVar.e;
                ct4Var2.r = sm7.n("video/mp2t");
                ct4Var2.s = sm7.n("application/id3");
                emb.u(ct4Var2, X02);
                break;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    public cw3() {
        this.a = (byte) 1;
        this.f = new z68(10);
        this.c = -9223372036854775807L;
    }
}
