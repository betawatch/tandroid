// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pv3 implements dy3 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public pv3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new wec[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // dy3
    public final void b(m88 m88Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (m88Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (m88Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (m88Var.a() == 0) {
                            z = false;
                        } else {
                            if (m88Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = m88Var.b;
                    int a = m88Var.a();
                    for (wec wecVar : (wec[]) this.g) {
                        m88Var.N(i);
                        wecVar.e(a, m88Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                m88 m88Var2 = (m88) this.f;
                ((wec) this.g).getClass();
                if (this.b) {
                    int a2 = m88Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(m88Var.a, m88Var.b, m88Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            m88Var2.N(0);
                            if (73 != m88Var2.A() || 68 != m88Var2.A() || 51 != m88Var2.A()) {
                                rtd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                m88Var2.O(3);
                                this.d = m88Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((wec) this.g).e(min2, m88Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // dy3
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

    @Override // dy3
    public final void e() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    vaf.p(this.c != -9223372036854775807L);
                    for (wec wecVar : (wec[]) this.g) {
                        wecVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((wec) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    vaf.p(this.c != -9223372036854775807L);
                    ((wec) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // dy3
    public final void f() {
        byte b = this.a;
    }

    @Override // dy3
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

    @Override // dy3
    public final void h(bb4 bb4Var, ljc ljcVar) {
        switch (this.a) {
            case 0:
                wec[] wecVarArr = (wec[]) this.g;
                for (int i = 0; i < wecVarArr.length; i++) {
                    kjc kjcVar = (kjc) ((List) this.f).get(i);
                    ljcVar.a();
                    ljcVar.b();
                    wec r0 = bb4Var.r0(ljcVar.d, 3);
                    hs4 hs4Var = new hs4();
                    ljcVar.b();
                    hs4Var.a = ljcVar.e;
                    hs4Var.r = yn7.n("video/mp2t");
                    hs4Var.s = yn7.n("application/dvbsubs");
                    hs4Var.v = Collections.singletonList(kjcVar.b);
                    hs4Var.d = kjcVar.a;
                    m0c.v(hs4Var, r0);
                    wecVarArr[i] = r0;
                }
                break;
            default:
                ljcVar.a();
                ljcVar.b();
                wec r02 = bb4Var.r0(ljcVar.d, 5);
                this.g = r02;
                hs4 hs4Var2 = new hs4();
                ljcVar.b();
                hs4Var2.a = ljcVar.e;
                hs4Var2.r = yn7.n("video/mp2t");
                hs4Var2.s = yn7.n("application/id3");
                m0c.v(hs4Var2, r02);
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public pv3() {
        this.a = (byte) 1;
        this.f = new m88(10);
        this.c = -9223372036854775807L;
    }
}
