// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cz3 implements y14 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public cz3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new m4e[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // y14
    public final void a(td8 td8Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (td8Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (td8Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (td8Var.a() == 0) {
                            z = false;
                        } else {
                            if (td8Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = td8Var.b;
                    int a = td8Var.a();
                    for (m4e m4eVar : (m4e[]) this.g) {
                        td8Var.N(i);
                        m4eVar.e(a, td8Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                td8 td8Var2 = (td8) this.f;
                ((m4e) this.g).getClass();
                if (this.b) {
                    int a2 = td8Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(td8Var.a, td8Var.b, td8Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            td8Var2.N(0);
                            if (73 != td8Var2.A() || 68 != td8Var2.A() || 51 != td8Var2.A()) {
                                flf.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                td8Var2.O(3);
                                this.d = td8Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((m4e) this.g).e(min2, td8Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // y14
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

    @Override // y14
    public final void d() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    v2h.q(this.c != -9223372036854775807L);
                    for (m4e m4eVar : (m4e[]) this.g) {
                        m4eVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((m4e) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    v2h.q(this.c != -9223372036854775807L);
                    ((m4e) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // y14
    public final void e() {
        byte b = this.a;
    }

    @Override // y14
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

    @Override // y14
    public final void g(nf4 nf4Var, j9e j9eVar) {
        switch (this.a) {
            case 0:
                m4e[] m4eVarArr = (m4e[]) this.g;
                for (int i = 0; i < m4eVarArr.length; i++) {
                    i9e i9eVar = (i9e) ((List) this.f).get(i);
                    j9eVar.a();
                    j9eVar.b();
                    m4e D0 = nf4Var.D0(j9eVar.d, 3);
                    ax4 ax4Var = new ax4();
                    j9eVar.b();
                    ax4Var.a = j9eVar.e;
                    ax4Var.r = ht7.n("video/mp2t");
                    ax4Var.s = ht7.n("application/dvbsubs");
                    ax4Var.v = Collections.singletonList(i9eVar.b);
                    ax4Var.d = i9eVar.a;
                    uwb.t(ax4Var, D0);
                    m4eVarArr[i] = D0;
                }
                break;
            default:
                j9eVar.a();
                j9eVar.b();
                m4e D02 = nf4Var.D0(j9eVar.d, 5);
                this.g = D02;
                ax4 ax4Var2 = new ax4();
                j9eVar.b();
                ax4Var2.a = j9eVar.e;
                ax4Var2.r = ht7.n("video/mp2t");
                ax4Var2.s = ht7.n("application/id3");
                uwb.t(ax4Var2, D02);
                break;
        }
    }

    private final void b() {
    }

    private final void h() {
    }

    public cz3() {
        this.a = (byte) 1;
        this.f = new td8(10);
        this.c = -9223372036854775807L;
    }
}
