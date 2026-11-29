// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sd0 implements h94 {
    public final n08 a;
    public final rd0 b;
    public final boolean c;
    public final dmf d;
    public byte e;
    public j94 f;
    public td0 g;
    public long h;
    public bj2[] i;
    public long j;
    public bj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public sd0(int i, dmf dmfVar) {
        this.d = dmfVar;
        this.c = (i & 1) == 0;
        this.a = new n08(12);
        this.b = new rd0();
        this.f = new odf((byte) 22);
        this.i = new bj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114  */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
        boolean z;
        bj2 bj2Var;
        int i;
        long j;
        int i2;
        int i3;
        bj2 bj2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((kc3) i94Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                v21Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                bj2 bj2Var3 = null;
                rd0 rd0Var = this.b;
                int i6 = 2;
                n08 n08Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(i94Var)) {
                            throw q08.a("AVI Header List not found", null);
                        }
                        ((kc3) i94Var).m(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((kc3) i94Var).c(n08Var.a, 0, 12, false);
                        n08Var.N(0);
                        rd0Var.a = n08Var.o();
                        rd0Var.b = n08Var.o();
                        rd0Var.c = 0;
                        if (rd0Var.a != 1414744396) {
                            throw q08.a("LIST expected, found: " + rd0Var.a, null);
                        }
                        int o = n08Var.o();
                        rd0Var.c = o;
                        if (o == 1819436136) {
                            this.l = rd0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw q08.a("hdrl expected, found: " + rd0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        n08 n08Var2 = new n08(i7);
                        ((kc3) i94Var).c(n08Var2.a, 0, i7, false);
                        d96 b2 = d96.b(1819436136, n08Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw q08.a("Unexpected header list type " + i8, null);
                        }
                        td0 td0Var = (td0) b2.a(td0.class);
                        if (td0Var == null) {
                            throw q08.a("AviHeader not found", null);
                        }
                        this.g = td0Var;
                        this.h = td0Var.c * td0Var.a;
                        ArrayList arrayList = new ArrayList();
                        iq5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            pd0 pd0Var = (pd0) listIterator.next();
                            if (pd0Var.getType() == 1819440243) {
                                d96 d96Var = (d96) pd0Var;
                                int i10 = i9 + 1;
                                ud0 ud0Var = (ud0) d96Var.a(ud0.class);
                                rfb rfbVar = (rfb) d96Var.a(rfb.class);
                                if (ud0Var == null) {
                                    rid.f("AviExtractor", "Missing Stream Header");
                                } else if (rfbVar == null) {
                                    rid.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = ud0Var.c;
                                    String str = ifc.a;
                                    long b0 = ifc.b0(ud0Var.d, ud0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    np4 np4Var = rfbVar.a;
                                    mp4 a = np4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = ud0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    tfb tfbVar = (tfb) d96Var.a(tfb.class);
                                    if (tfbVar != null) {
                                        a.b = tfbVar.a;
                                    }
                                    int h = hi7.h(np4Var.t);
                                    if (h == 1 || h == i6) {
                                        y4c e0 = this.f.e0(i9, h);
                                        np4 np4Var2 = new np4(a);
                                        e0.g(np4Var2);
                                        e0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        bj2Var = new bj2(i9, ud0Var, e0, hi7.a(np4Var2.t, np4Var2.l));
                                        if (bj2Var != null) {
                                            arrayList.add(bj2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                bj2Var = null;
                                if (bj2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (bj2[]) arrayList.toArray(new bj2[i12]);
                        this.f.B();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((kc3) i94Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((kc3) i94Var).d(n08Var.a, 0, 12, false);
                        kc3 kc3Var = (kc3) i94Var;
                        kc3Var.f = 0;
                        n08Var.N(0);
                        rd0Var.a = n08Var.o();
                        rd0Var.b = n08Var.o();
                        rd0Var.c = 0;
                        int o2 = n08Var.o();
                        int i13 = rd0Var.a;
                        if (i13 == 1179011410) {
                            kc3Var.m(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = kc3Var.d + rd0Var.b + 8;
                            return 0;
                        }
                        long j6 = kc3Var.d;
                        this.m = j6;
                        this.n = j6 + rd0Var.b + 8;
                        if (!this.p) {
                            td0 td0Var2 = this.g;
                            td0Var2.getClass();
                            if ((td0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.m0(new qd0(this.h));
                            this.p = true;
                        }
                        this.j = kc3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((kc3) i94Var).c(n08Var.a, 0, 8, false);
                        n08Var.N(0);
                        int o3 = n08Var.o();
                        int o4 = n08Var.o();
                        if (o3 != 829973609) {
                            this.j = ((kc3) i94Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        n08 n08Var3 = new n08(this.o);
                        ((kc3) i94Var).c(n08Var3.a, 0, this.o, false);
                        if (n08Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = n08Var3.b;
                            n08Var3.O(8);
                            long o5 = n08Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            n08Var3.N(i14);
                        }
                        while (n08Var3.a() >= 16) {
                            int o6 = n08Var3.o();
                            int o7 = n08Var3.o();
                            long o8 = n08Var3.o() + j;
                            n08Var3.O(i5);
                            bj2[] bj2VarArr = this.i;
                            int length = bj2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    bj2Var2 = bj2VarArr[i3];
                                    i3 = (bj2Var2.c == o6 || bj2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    bj2Var2 = null;
                                }
                            }
                            if (bj2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (bj2Var2.m == -1) {
                                    bj2Var2.m = o8;
                                }
                                if (z2 || bj2Var2.f) {
                                    int i15 = bj2Var2.l;
                                    int[] iArr = bj2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = bj2Var2.n;
                                        bj2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = bj2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        bj2Var2.o = iArr;
                                    }
                                    long[] jArr2 = bj2Var2.n;
                                    int i16 = bj2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = bj2Var2.k;
                                    bj2Var2.l = i16 + 1;
                                }
                                bj2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (bj2 bj2Var4 : this.i) {
                            bj2Var4.n = Arrays.copyOf(bj2Var4.n, bj2Var4.l);
                            bj2Var4.o = Arrays.copyOf(bj2Var4.o, bj2Var4.l);
                            if (bj2Var4.f && bj2Var4.a.f != 0 && (i2 = bj2Var4.l) > 0) {
                                bj2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        j94 j94Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            j94Var.m0(new qd0(j8));
                        } else {
                            j94Var.m0(new qd0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((kc3) i94Var).d >= this.n) {
                            return -1;
                        }
                        bj2 bj2Var5 = this.k;
                        if (bj2Var5 != null) {
                            y4c y4cVar = bj2Var5.b;
                            int i17 = bj2Var5.i;
                            int f = i17 - y4cVar.f(i94Var, i17, false);
                            bj2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (bj2Var5.h > 0) {
                                    int i18 = bj2Var5.j;
                                    y4cVar.a((bj2Var5.e * i18) / bj2Var5.g, (bj2Var5.f || Arrays.binarySearch(bj2Var5.o, i18) >= 0) ? 1 : 0, bj2Var5.h, 0, null);
                                }
                                bj2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        kc3 kc3Var2 = (kc3) i94Var;
                        if ((kc3Var2.d & 1) == 1) {
                            kc3Var2.m(1, false);
                        }
                        kc3Var2.d(n08Var.a, 0, 12, false);
                        n08Var.N(0);
                        int o9 = n08Var.o();
                        if (o9 == 1414744396) {
                            n08Var.N(8);
                            kc3Var2.m(n08Var.o() == 1769369453 ? 12 : 8, false);
                            kc3Var2.f = 0;
                            return 0;
                        }
                        int o10 = n08Var.o();
                        if (o9 == 1263424842) {
                            this.j = kc3Var2.d + o10 + 8;
                            return 0;
                        }
                        kc3Var2.m(8, false);
                        kc3Var2.f = 0;
                        for (bj2 bj2Var6 : this.i) {
                            if (bj2Var6.c == o9 || bj2Var6.d == o9) {
                                bj2Var3 = bj2Var6;
                                if (bj2Var3 != null) {
                                    this.j = kc3Var2.d + o10;
                                    return 0;
                                }
                                bj2Var3.h = o10;
                                bj2Var3.i = o10;
                                this.k = bj2Var3;
                                return 0;
                            }
                        }
                        if (bj2Var3 != null) {
                        }
                        break;
                    default:
                        no5.f();
                        return 0;
                }
            } else {
                ((kc3) i94Var).m((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        n08 n08Var = this.a;
        ((kc3) i94Var).d(n08Var.a, 0, 12, false);
        n08Var.N(0);
        if (n08Var.o() == 1179011410) {
            n08Var.O(4);
            if (n08Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // h94
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (bj2 bj2Var : this.i) {
            if (bj2Var.l == 0) {
                bj2Var.j = 0;
            } else {
                bj2Var.j = bj2Var.o[ifc.f(bj2Var.n, j, true)];
            }
        }
        if (j != 0) {
            this.e = (byte) 6;
        } else if (this.i.length == 0) {
            this.e = (byte) 0;
        } else {
            this.e = (byte) 3;
        }
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.e = (byte) 0;
        if (this.c) {
            j94Var = new bj4(j94Var, this.d);
        }
        this.f = j94Var;
        this.j = -1L;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
