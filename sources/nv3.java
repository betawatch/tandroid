// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nv3 implements by3 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public nv3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new dcc[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // by3
    public final void b(s68 s68Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (s68Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (s68Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (s68Var.a() == 0) {
                            z = false;
                        } else {
                            if (s68Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = s68Var.b;
                    int a = s68Var.a();
                    for (dcc dccVar : (dcc[]) this.g) {
                        s68Var.N(i);
                        dccVar.e(a, s68Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                s68 s68Var2 = (s68) this.f;
                ((dcc) this.g).getClass();
                if (this.b) {
                    int a2 = s68Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(s68Var.a, s68Var.b, s68Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            s68Var2.N(0);
                            if (73 != s68Var2.A() || 68 != s68Var2.A() || 51 != s68Var2.A()) {
                                jqd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                s68Var2.O(3);
                                this.d = s68Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((dcc) this.g).e(min2, s68Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // by3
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

    @Override // by3
    public final void e() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    k7f.p(this.c != -9223372036854775807L);
                    for (dcc dccVar : (dcc[]) this.g) {
                        dccVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((dcc) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    k7f.p(this.c != -9223372036854775807L);
                    ((dcc) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // by3
    public final void f() {
        byte b = this.a;
    }

    @Override // by3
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

    @Override // by3
    public final void h(db4 db4Var, tgc tgcVar) {
        switch (this.a) {
            case 0:
                dcc[] dccVarArr = (dcc[]) this.g;
                for (int i = 0; i < dccVarArr.length; i++) {
                    sgc sgcVar = (sgc) ((List) this.f).get(i);
                    tgcVar.a();
                    tgcVar.b();
                    dcc m0 = db4Var.m0(tgcVar.d, 3);
                    gs4 gs4Var = new gs4();
                    tgcVar.b();
                    gs4Var.a = tgcVar.e;
                    gs4Var.r = tm7.n("video/mp2t");
                    gs4Var.s = tm7.n("application/dvbsubs");
                    gs4Var.v = Collections.singletonList(sgcVar.b);
                    gs4Var.d = sgcVar.a;
                    j4c.v(gs4Var, m0);
                    dccVarArr[i] = m0;
                }
                break;
            default:
                tgcVar.a();
                tgcVar.b();
                dcc m02 = db4Var.m0(tgcVar.d, 5);
                this.g = m02;
                gs4 gs4Var2 = new gs4();
                tgcVar.b();
                gs4Var2.a = tgcVar.e;
                gs4Var2.r = tm7.n("video/mp2t");
                gs4Var2.s = tm7.n("application/id3");
                j4c.v(gs4Var2, m02);
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public nv3() {
        this.a = (byte) 1;
        this.f = new s68(10);
        this.c = -9223372036854775807L;
    }
}
