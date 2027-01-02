// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dt3 implements wv3 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public dt3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new p8f[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // wv3
    public final void a(r18 r18Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (r18Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (r18Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (r18Var.a() == 0) {
                            z = false;
                        } else {
                            if (r18Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = r18Var.b;
                    int a = r18Var.a();
                    for (p8f p8fVar : (p8f[]) this.g) {
                        r18Var.N(i);
                        p8fVar.e(a, r18Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                r18 r18Var2 = (r18) this.f;
                ((p8f) this.g).getClass();
                if (this.b) {
                    int a2 = r18Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(r18Var.a, r18Var.b, r18Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            r18Var2.N(0);
                            if (73 != r18Var2.A() || 68 != r18Var2.A() || 51 != r18Var2.A()) {
                                dog.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                r18Var2.O(3);
                                this.d = r18Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((p8f) this.g).e(min2, r18Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // wv3
    public final void b() {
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

    @Override // wv3
    public final void c() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    d7i.q(this.c != -9223372036854775807L);
                    for (p8f p8fVar : (p8f[]) this.g) {
                        p8fVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((p8f) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    d7i.q(this.c != -9223372036854775807L);
                    ((p8f) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // wv3
    public final void d() {
        byte b = this.a;
    }

    @Override // wv3
    public final void e(int i, long j) {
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

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        switch (this.a) {
            case 0:
                p8f[] p8fVarArr = (p8f[]) this.g;
                for (int i = 0; i < p8fVarArr.length; i++) {
                    kdf kdfVar = (kdf) ((List) this.f).get(i);
                    ldfVar.a();
                    ldfVar.b();
                    p8f D1 = g84Var.D1(ldfVar.d, 3);
                    vo4 vo4Var = new vo4();
                    ldfVar.b();
                    vo4Var.a = ldfVar.e;
                    vo4Var.r = ch7.n("video/mp2t");
                    vo4Var.s = ch7.n("application/dvbsubs");
                    vo4Var.v = Collections.singletonList(kdfVar.b);
                    vo4Var.d = kdfVar.a;
                    dja.s(vo4Var, D1);
                    p8fVarArr[i] = D1;
                }
                break;
            default:
                ldfVar.a();
                ldfVar.b();
                p8f D12 = g84Var.D1(ldfVar.d, 5);
                this.g = D12;
                vo4 vo4Var2 = new vo4();
                ldfVar.b();
                vo4Var2.a = ldfVar.e;
                vo4Var2.r = ch7.n("video/mp2t");
                vo4Var2.s = ch7.n("application/id3");
                dja.s(vo4Var2, D12);
                break;
        }
    }

    private final void g() {
    }

    private final void h() {
    }

    public dt3() {
        this.a = (byte) 1;
        this.f = new r18(10);
        this.c = -9223372036854775807L;
    }
}
