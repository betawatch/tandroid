// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bt3 implements mv3 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public bt3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new v5c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // mv3
    public final void b(i18 i18Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (i18Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (i18Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (i18Var.a() == 0) {
                            z = false;
                        } else {
                            if (i18Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = i18Var.b;
                    int a = i18Var.a();
                    for (v5c v5cVar : (v5c[]) this.g) {
                        i18Var.N(i);
                        v5cVar.e(a, i18Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                i18 i18Var2 = (i18) this.f;
                ((v5c) this.g).getClass();
                if (this.b) {
                    int a2 = i18Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(i18Var.a, i18Var.b, i18Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            i18Var2.N(0);
                            if (73 != i18Var2.A() || 68 != i18Var2.A() || 51 != i18Var2.A()) {
                                xjd.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                i18Var2.O(3);
                                this.d = i18Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((v5c) this.g).e(min2, i18Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // mv3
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

    @Override // mv3
    public final void e() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    u0f.p(this.c != -9223372036854775807L);
                    for (v5c v5cVar : (v5c[]) this.g) {
                        v5cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((v5c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    u0f.p(this.c != -9223372036854775807L);
                    ((v5c) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // mv3
    public final void f() {
        byte b = this.a;
    }

    @Override // mv3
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

    @Override // mv3
    public final void h(r84 r84Var, iac iacVar) {
        switch (this.a) {
            case 0:
                v5c[] v5cVarArr = (v5c[]) this.g;
                for (int i = 0; i < v5cVarArr.length; i++) {
                    hac hacVar = (hac) ((List) this.f).get(i);
                    iacVar.a();
                    iacVar.b();
                    v5c e0 = r84Var.e0(iacVar.d, 3);
                    mp4 mp4Var = new mp4();
                    iacVar.b();
                    mp4Var.a = iacVar.e;
                    mp4Var.r = oi7.n("video/mp2t");
                    mp4Var.s = oi7.n("application/dvbsubs");
                    mp4Var.v = Collections.singletonList(hacVar.b);
                    mp4Var.d = hacVar.a;
                    irb.w(mp4Var, e0);
                    v5cVarArr[i] = e0;
                }
                break;
            default:
                iacVar.a();
                iacVar.b();
                v5c e02 = r84Var.e0(iacVar.d, 5);
                this.g = e02;
                mp4 mp4Var2 = new mp4();
                iacVar.b();
                mp4Var2.a = iacVar.e;
                mp4Var2.r = oi7.n("video/mp2t");
                mp4Var2.s = oi7.n("application/id3");
                irb.w(mp4Var2, e02);
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public bt3() {
        this.a = (byte) 1;
        this.f = new i18(10);
        this.c = -9223372036854775807L;
    }
}
