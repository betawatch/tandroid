// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ov3 implements cy3 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public ov3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new hcc[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // cy3
    public final void b(v68 v68Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (v68Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (v68Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (v68Var.a() == 0) {
                            z = false;
                        } else {
                            if (v68Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = v68Var.b;
                    int a = v68Var.a();
                    for (hcc hccVar : (hcc[]) this.g) {
                        v68Var.N(i);
                        hccVar.e(a, v68Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                v68 v68Var2 = (v68) this.f;
                ((hcc) this.g).getClass();
                if (this.b) {
                    int a2 = v68Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(v68Var.a, v68Var.b, v68Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            v68Var2.N(0);
                            if (73 != v68Var2.A() || 68 != v68Var2.A() || 51 != v68Var2.A()) {
                                nqd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                v68Var2.O(3);
                                this.d = v68Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((hcc) this.g).e(min2, v68Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // cy3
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

    @Override // cy3
    public final void e() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    o7f.p(this.c != -9223372036854775807L);
                    for (hcc hccVar : (hcc[]) this.g) {
                        hccVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((hcc) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    o7f.p(this.c != -9223372036854775807L);
                    ((hcc) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // cy3
    public final void f() {
        byte b = this.a;
    }

    @Override // cy3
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

    @Override // cy3
    public final void h(eb4 eb4Var, xgc xgcVar) {
        switch (this.a) {
            case 0:
                hcc[] hccVarArr = (hcc[]) this.g;
                for (int i = 0; i < hccVarArr.length; i++) {
                    wgc wgcVar = (wgc) ((List) this.f).get(i);
                    xgcVar.a();
                    xgcVar.b();
                    hcc m0 = eb4Var.m0(xgcVar.d, 3);
                    hs4 hs4Var = new hs4();
                    xgcVar.b();
                    hs4Var.a = xgcVar.e;
                    hs4Var.r = wm7.n("video/mp2t");
                    hs4Var.s = wm7.n("application/dvbsubs");
                    hs4Var.v = Collections.singletonList(wgcVar.b);
                    hs4Var.d = wgcVar.a;
                    n4c.v(hs4Var, m0);
                    hccVarArr[i] = m0;
                }
                break;
            default:
                xgcVar.a();
                xgcVar.b();
                hcc m02 = eb4Var.m0(xgcVar.d, 5);
                this.g = m02;
                hs4 hs4Var2 = new hs4();
                xgcVar.b();
                hs4Var2.a = xgcVar.e;
                hs4Var2.r = wm7.n("video/mp2t");
                hs4Var2.s = wm7.n("application/id3");
                n4c.v(hs4Var2, m02);
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public ov3() {
        this.a = (byte) 1;
        this.f = new v68(10);
        this.c = -9223372036854775807L;
    }
}
