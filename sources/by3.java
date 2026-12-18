// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class by3 implements x04 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public by3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new rkc[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // x04
    public final void b(jd8 jd8Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (jd8Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (jd8Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (jd8Var.a() == 0) {
                            z = false;
                        } else {
                            if (jd8Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = jd8Var.b;
                    int a = jd8Var.a();
                    for (rkc rkcVar : (rkc[]) this.g) {
                        jd8Var.N(i);
                        rkcVar.e(a, jd8Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                jd8 jd8Var2 = (jd8) this.f;
                ((rkc) this.g).getClass();
                if (this.b) {
                    int a2 = jd8Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(jd8Var.a, jd8Var.b, jd8Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            jd8Var2.N(0);
                            if (73 != jd8Var2.A() || 68 != jd8Var2.A() || 51 != jd8Var2.A()) {
                                v0e.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                jd8Var2.O(3);
                                this.d = jd8Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((rkc) this.g).e(min2, jd8Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // x04
    public final void d() {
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

    @Override // x04
    public final void e() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    nif.q(this.c != -9223372036854775807L);
                    for (rkc rkcVar : (rkc[]) this.g) {
                        rkcVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((rkc) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    nif.q(this.c != -9223372036854775807L);
                    ((rkc) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // x04
    public final void f() {
        byte b = this.a;
    }

    @Override // x04
    public final void g(int i, long j) {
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

    @Override // x04
    public final void h(re4 re4Var, mpc mpcVar) {
        switch (this.a) {
            case 0:
                rkc[] rkcVarArr = (rkc[]) this.g;
                for (int i = 0; i < rkcVarArr.length; i++) {
                    lpc lpcVar = (lpc) ((List) this.f).get(i);
                    mpcVar.a();
                    mpcVar.b();
                    rkc I1 = re4Var.I1(mpcVar.d, 3);
                    dw4 dw4Var = new dw4();
                    mpcVar.b();
                    dw4Var.a = mpcVar.e;
                    dw4Var.r = ns7.n("video/mp2t");
                    dw4Var.s = ns7.n("application/dvbsubs");
                    dw4Var.v = Collections.singletonList(lpcVar.b);
                    dw4Var.d = lpcVar.a;
                    cyb.t(dw4Var, I1);
                    rkcVarArr[i] = I1;
                }
                break;
            default:
                mpcVar.a();
                mpcVar.b();
                rkc I12 = re4Var.I1(mpcVar.d, 5);
                this.g = I12;
                dw4 dw4Var2 = new dw4();
                mpcVar.b();
                dw4Var2.a = mpcVar.e;
                dw4Var2.r = ns7.n("video/mp2t");
                dw4Var2.s = ns7.n("application/id3");
                cyb.t(dw4Var2, I12);
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public by3() {
        this.a = (byte) 1;
        this.f = new jd8(10);
        this.c = -9223372036854775807L;
    }
}
