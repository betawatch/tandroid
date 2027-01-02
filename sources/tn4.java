// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tn4 implements e84 {
    public final r18 a = new r18(4);
    public final r18 b = new r18(9);
    public final r18 c = new r18(11);
    public final r18 d = new r18();
    public final gu9 e;
    public g84 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public w50 o;
    public cpf p;

    public tn4() {
        gu9 gu9Var = new gu9(new gp3());
        gu9Var.b = -9223372036854775807L;
        gu9Var.c = new long[0];
        gu9Var.d = new long[0];
        this.e = gu9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        long j;
        long j2;
        short s;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        byte b;
        this.f.getClass();
        while (true) {
            byte b2 = this.g;
            if (b2 == 1) {
                r18 r18Var = this.b;
                if (!((ab3) f84Var).f(r18Var.a, 0, 9, true)) {
                    return -1;
                }
                r18Var.N(0);
                r18Var.O(4);
                int A = r18Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new w50(this.f.D1(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new cpf(this.f.D1(9, 2));
                } else {
                    b = 2;
                }
                this.f.J0();
                this.j = r18Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((ab3) f84Var).h(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                r18 r18Var2 = this.c;
                if (!((ab3) f84Var).f(r18Var2.a, 0, 11, true)) {
                    return -1;
                }
                r18Var2.N(0);
                this.k = r18Var2.A();
                this.l = r18Var2.D();
                this.m = r18Var2.D();
                this.m = ((r18Var2.A() << 24) | this.m) * 1000;
                r18Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    fce.a();
                    return 0;
                }
                boolean z6 = this.h;
                gu9 gu9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (gu9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((ab3) f84Var).h(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                r18 g = g((ab3) f84Var);
                                if (g.A() == 2 && "onMetaData".equals(gu9.s(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap r = gu9.r(g);
                                    Object obj = r.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            gu9Var.b = (long) (doubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = r.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            gu9Var.c = new long[size];
                                            gu9Var.d = new long[size];
                                            for (int i2 = 0; i2 < size; i2++) {
                                                Object obj5 = list.get(i2);
                                                Object obj6 = list2.get(i2);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    gu9Var.c = new long[0];
                                                    gu9Var.d = new long[0];
                                                    break;
                                                }
                                                gu9Var.c[i2] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                gu9Var.d[i2] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = gu9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.I1(new vq5(j4, gu9Var.d, gu9Var.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.I1(new je0(-9223372036854775807L));
                                this.n = true;
                            }
                            cpf cpfVar = this.p;
                            r18 g2 = g((ab3) f84Var);
                            cpfVar.getClass();
                            int A2 = g2.A();
                            int i3 = (A2 >> 4) & 15;
                            int i4 = A2 & 15;
                            if (i4 != 7) {
                                throw new yqe(dja.j(i4, "Video format not supported: "));
                            }
                            cpfVar.g = i3;
                            if (i3 != 5) {
                                r18 r18Var3 = cpfVar.b;
                                p8f p8fVar = (p8f) cpfVar.a;
                                r18 r18Var4 = cpfVar.c;
                                int A3 = g2.A();
                                g2.f(3);
                                byte[] bArr = g2.a;
                                j3 = -9223372036854775807L;
                                int i5 = g2.b;
                                int i6 = i5 + 1;
                                g2.b = i6;
                                int i7 = ((bArr[i5] & 255) << 24) >> 8;
                                g2.b = i5 + 2;
                                int i8 = i7 | ((bArr[i6] & 255) << 8);
                                g2.b = i5 + 3;
                                long j5 = ((i8 | (bArr[r5] & 255)) * 1000) + j2;
                                if (A3 == 0 && !cpfVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    r18 r18Var5 = new r18(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    fe0 a = fe0.a(r18Var5);
                                    cpfVar.d = a.b;
                                    vo4 vo4Var = new vo4();
                                    vo4Var.r = ch7.n("video/x-flv");
                                    vo4Var.s = ch7.n("video/avc");
                                    vo4Var.k = a.l;
                                    vo4Var.z = a.c;
                                    vo4Var.A = a.d;
                                    vo4Var.H = a.k;
                                    vo4Var.v = a.a;
                                    dja.s(vo4Var, p8fVar);
                                    cpfVar.e = true;
                                } else if (A3 == 1 && cpfVar.e) {
                                    int i9 = cpfVar.g == 1 ? 1 : 0;
                                    if (cpfVar.f || i9 != 0) {
                                        byte[] bArr3 = r18Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i10 = 4 - cpfVar.d;
                                        int i11 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i10, cpfVar.d, r18Var4.a);
                                            r18Var4.N(0);
                                            int E = r18Var4.E();
                                            r18Var3.N(0);
                                            p8fVar.e(i, r18Var3);
                                            p8fVar.e(E, g2);
                                            i11 = i11 + 4 + E;
                                            i = 4;
                                        }
                                        ((p8f) cpfVar.a).a(j5, i9, i11, 0, null);
                                        cpfVar.f = true;
                                        z3 = true;
                                        if (z3) {
                                            z = true;
                                            z2 = true;
                                        }
                                    }
                                }
                                z3 = false;
                                if (z3) {
                                }
                            } else {
                                j3 = -9223372036854775807L;
                            }
                            z = false;
                            z2 = true;
                        }
                    } else {
                        if (!this.n) {
                            this.f.I1(new je0(-9223372036854775807L));
                            this.n = true;
                        }
                        w50 w50Var = this.o;
                        r18 g3 = g((ab3) f84Var);
                        p8f p8fVar2 = (p8f) w50Var.a;
                        if (w50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i12 = (A4 >> 4) & 15;
                            w50Var.d = i12;
                            if (i12 == 2) {
                                int i13 = w50.e[(A4 >> 2) & 3];
                                vo4 vo4Var2 = new vo4();
                                vo4Var2.r = ch7.n("video/x-flv");
                                vo4Var2.s = ch7.n("audio/mpeg");
                                vo4Var2.M = 1;
                                vo4Var2.O = i13;
                                dja.s(vo4Var2, p8fVar2);
                                w50Var.c = true;
                            } else {
                                if (i12 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i12 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i12 != 10) {
                                    throw new yqe("Audio format not supported: " + w50Var.d);
                                }
                                vo4 vo4Var3 = new vo4();
                                vo4Var3.r = ch7.n("video/x-flv");
                                vo4Var3.s = ch7.n(str);
                                vo4Var3.M = 1;
                                vo4Var3.O = 8000;
                                dja.s(vo4Var3, p8fVar2);
                                w50Var.c = true;
                            }
                            w50Var.b = true;
                        }
                        p8f p8fVar3 = (p8f) w50Var.a;
                        if (w50Var.d == 2) {
                            int a2 = g3.a();
                            p8fVar3.e(a2, g3);
                            ((p8f) w50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !w50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = vm2.j(new ue1(a3, bArr4), false);
                                vo4 vo4Var4 = new vo4();
                                vo4Var4.r = ch7.n("video/x-flv");
                                vo4Var4.s = ch7.n("audio/mp4a-latm");
                                vo4Var4.k = j6.c;
                                vo4Var4.M = j6.b;
                                vo4Var4.O = j6.a;
                                vo4Var4.v = Collections.singletonList(bArr4);
                                dja.s(vo4Var4, p8fVar3);
                                w50Var.c = true;
                            } else if (w50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                p8fVar3.e(a4, g3);
                                ((p8f) w50Var.a).a(j2, 1, a4, 0, null);
                            }
                            z = false;
                            z2 = true;
                            j3 = -9223372036854775807L;
                        }
                        z = true;
                        z2 = true;
                        j3 = -9223372036854775807L;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        this.i = gu9Var.b != j3 ? -this.m : 0L;
                    }
                    this.j = 4;
                    this.g = (byte) 2;
                    if (!z2) {
                        return 0;
                    }
                } else {
                    j = this.m;
                }
                j2 = j;
                s = this.k;
                if (s == 8) {
                }
                int i14 = 4;
                if (s == 9) {
                }
                j3 = -9223372036854775807L;
                if (s == 18) {
                }
                ((ab3) f84Var).h(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = gu9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        r18 r18Var = this.a;
        ab3 ab3Var = (ab3) f84Var;
        ab3Var.j(r18Var.a, 0, 3, false);
        r18Var.N(0);
        if (r18Var.D() == 4607062) {
            ab3Var.j(r18Var.a, 0, 2, false);
            r18Var.N(0);
            if ((r18Var.H() & jq7.Y3) == 0) {
                ab3Var.j(r18Var.a, 0, 4, false);
                r18Var.N(0);
                int m = r18Var.m();
                ab3Var.f = 0;
                ab3Var.a(m, false);
                ab3Var.j(r18Var.a, 0, 4, false);
                r18Var.N(0);
                if (r18Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.f = g84Var;
    }

    public final r18 g(ab3 ab3Var) {
        int i = this.l;
        r18 r18Var = this.d;
        byte[] bArr = r18Var.a;
        if (i > bArr.length) {
            r18Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            r18Var.N(0);
        }
        r18Var.M(this.l);
        ab3Var.f(r18Var.a, 0, this.l, false);
        return r18Var;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
