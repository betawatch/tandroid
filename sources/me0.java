// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class me0 implements pe4 {
    public final jd8 a;
    public final le0 b;
    public final boolean c;
    public final jsf d;
    public byte e;
    public re4 f;
    public ne0 g;
    public long h;
    public hl2[] i;
    public long j;
    public hl2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public me0(int i, jsf jsfVar) {
        this.d = jsfVar;
        this.c = (i & 1) == 0;
        this.a = new jd8(12);
        this.b = new le0();
        this.f = new jsf((byte) 23);
        this.i = new hl2[0];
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
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        boolean z;
        hl2 hl2Var;
        int i;
        long j;
        int i2;
        int i3;
        hl2 hl2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((tf3) qe4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                w31Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                hl2 hl2Var3 = null;
                le0 le0Var = this.b;
                int i6 = 2;
                jd8 jd8Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(qe4Var)) {
                            throw md8.a("AVI Header List not found", null);
                        }
                        ((tf3) qe4Var).h(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((tf3) qe4Var).f(jd8Var.a, 0, 12, false);
                        jd8Var.N(0);
                        le0Var.a = jd8Var.o();
                        le0Var.b = jd8Var.o();
                        le0Var.c = 0;
                        if (le0Var.a != 1414744396) {
                            throw md8.a("LIST expected, found: " + le0Var.a, null);
                        }
                        int o = jd8Var.o();
                        le0Var.c = o;
                        if (o == 1819436136) {
                            this.l = le0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw md8.a("hdrl expected, found: " + le0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        jd8 jd8Var2 = new jd8(i7);
                        ((tf3) qe4Var).f(jd8Var2.a, 0, i7, false);
                        cj6 b2 = cj6.b(1819436136, jd8Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw md8.a("Unexpected header list type " + i8, null);
                        }
                        ne0 ne0Var = (ne0) b2.a(ne0.class);
                        if (ne0Var == null) {
                            throw md8.a("AviHeader not found", null);
                        }
                        this.g = ne0Var;
                        this.h = ne0Var.c * ne0Var.a;
                        ArrayList arrayList = new ArrayList();
                        xu4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            je0 je0Var = (je0) listIterator.next();
                            if (je0Var.getType() == 1819440243) {
                                cj6 cj6Var = (cj6) je0Var;
                                int i10 = i9 + 1;
                                oe0 oe0Var = (oe0) cj6Var.a(oe0.class);
                                qub qubVar = (qub) cj6Var.a(qub.class);
                                if (oe0Var == null) {
                                    v0e.g("AviExtractor", "Missing Stream Header");
                                } else if (qubVar == null) {
                                    v0e.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = oe0Var.c;
                                    String str = ovc.a;
                                    long g0 = ovc.g0(oe0Var.d, oe0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    ew4 ew4Var = qubVar.a;
                                    dw4 a = ew4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = oe0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    sub subVar = (sub) cj6Var.a(sub.class);
                                    if (subVar != null) {
                                        a.b = subVar.a;
                                    }
                                    int h = ns7.h(ew4Var.t);
                                    if (h == 1 || h == i6) {
                                        rkc I1 = this.f.I1(i9, h);
                                        ew4 ew4Var2 = new ew4(a);
                                        I1.g(ew4Var2);
                                        I1.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        hl2Var = new hl2(i9, oe0Var, I1, ns7.a(ew4Var2.t, ew4Var2.l));
                                        if (hl2Var != null) {
                                            arrayList.add(hl2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                hl2Var = null;
                                if (hl2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (hl2[]) arrayList.toArray(new hl2[i12]);
                        this.f.E0();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((tf3) qe4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((tf3) qe4Var).l(jd8Var.a, 0, 12, false);
                        tf3 tf3Var = (tf3) qe4Var;
                        tf3Var.f = 0;
                        jd8Var.N(0);
                        le0Var.a = jd8Var.o();
                        le0Var.b = jd8Var.o();
                        le0Var.c = 0;
                        int o2 = jd8Var.o();
                        int i13 = le0Var.a;
                        if (i13 == 1179011410) {
                            tf3Var.h(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = tf3Var.d + le0Var.b + 8;
                            return 0;
                        }
                        long j6 = tf3Var.d;
                        this.m = j6;
                        this.n = j6 + le0Var.b + 8;
                        if (!this.p) {
                            ne0 ne0Var2 = this.g;
                            ne0Var2.getClass();
                            if ((ne0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.S1(new ke0(this.h));
                            this.p = true;
                        }
                        this.j = tf3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((tf3) qe4Var).f(jd8Var.a, 0, 8, false);
                        jd8Var.N(0);
                        int o3 = jd8Var.o();
                        int o4 = jd8Var.o();
                        if (o3 != 829973609) {
                            this.j = ((tf3) qe4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        jd8 jd8Var3 = new jd8(this.o);
                        ((tf3) qe4Var).f(jd8Var3.a, 0, this.o, false);
                        if (jd8Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = jd8Var3.b;
                            jd8Var3.O(8);
                            long o5 = jd8Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            jd8Var3.N(i14);
                        }
                        while (jd8Var3.a() >= 16) {
                            int o6 = jd8Var3.o();
                            int o7 = jd8Var3.o();
                            long o8 = jd8Var3.o() + j;
                            jd8Var3.O(i5);
                            hl2[] hl2VarArr = this.i;
                            int length = hl2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    hl2Var2 = hl2VarArr[i3];
                                    i3 = (hl2Var2.c == o6 || hl2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    hl2Var2 = null;
                                }
                            }
                            if (hl2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (hl2Var2.m == -1) {
                                    hl2Var2.m = o8;
                                }
                                if (z2 || hl2Var2.f) {
                                    int i15 = hl2Var2.l;
                                    int[] iArr = hl2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = hl2Var2.n;
                                        hl2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = hl2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        hl2Var2.o = iArr;
                                    }
                                    long[] jArr2 = hl2Var2.n;
                                    int i16 = hl2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = hl2Var2.k;
                                    hl2Var2.l = i16 + 1;
                                }
                                hl2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (hl2 hl2Var4 : this.i) {
                            hl2Var4.n = Arrays.copyOf(hl2Var4.n, hl2Var4.l);
                            hl2Var4.o = Arrays.copyOf(hl2Var4.o, hl2Var4.l);
                            if (hl2Var4.f && hl2Var4.a.f != 0 && (i2 = hl2Var4.l) > 0) {
                                hl2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        re4 re4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            re4Var.S1(new ke0(j8));
                        } else {
                            re4Var.S1(new ke0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((tf3) qe4Var).d >= this.n) {
                            return -1;
                        }
                        hl2 hl2Var5 = this.k;
                        if (hl2Var5 != null) {
                            rkc rkcVar = hl2Var5.b;
                            int i17 = hl2Var5.i;
                            int f = i17 - rkcVar.f(qe4Var, i17, false);
                            hl2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (hl2Var5.h > 0) {
                                    int i18 = hl2Var5.j;
                                    rkcVar.a((hl2Var5.e * i18) / hl2Var5.g, (hl2Var5.f || Arrays.binarySearch(hl2Var5.o, i18) >= 0) ? 1 : 0, hl2Var5.h, 0, null);
                                }
                                hl2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        tf3 tf3Var2 = (tf3) qe4Var;
                        if ((tf3Var2.d & 1) == 1) {
                            tf3Var2.h(1, false);
                        }
                        tf3Var2.l(jd8Var.a, 0, 12, false);
                        jd8Var.N(0);
                        int o9 = jd8Var.o();
                        if (o9 == 1414744396) {
                            jd8Var.N(8);
                            tf3Var2.h(jd8Var.o() == 1769369453 ? 12 : 8, false);
                            tf3Var2.f = 0;
                            return 0;
                        }
                        int o10 = jd8Var.o();
                        if (o9 == 1263424842) {
                            this.j = tf3Var2.d + o10 + 8;
                            return 0;
                        }
                        tf3Var2.h(8, false);
                        tf3Var2.f = 0;
                        for (hl2 hl2Var6 : this.i) {
                            if (hl2Var6.c == o9 || hl2Var6.d == o9) {
                                hl2Var3 = hl2Var6;
                                if (hl2Var3 != null) {
                                    this.j = tf3Var2.d + o10;
                                    return 0;
                                }
                                hl2Var3.h = o10;
                                hl2Var3.i = o10;
                                this.k = hl2Var3;
                                return 0;
                            }
                        }
                        if (hl2Var3 != null) {
                        }
                        break;
                    default:
                        wd5.i();
                        return 0;
                }
            } else {
                ((tf3) qe4Var).h((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        jd8 jd8Var = this.a;
        ((tf3) qe4Var).l(jd8Var.a, 0, 12, false);
        jd8Var.N(0);
        if (jd8Var.o() == 1179011410) {
            jd8Var.O(4);
            if (jd8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (hl2 hl2Var : this.i) {
            if (hl2Var.l == 0) {
                hl2Var.j = 0;
            } else {
                hl2Var.j = hl2Var.o[ovc.f(hl2Var.n, j, true)];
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

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.e = (byte) 0;
        if (this.c) {
            re4Var = new pp4(re4Var, this.d);
        }
        this.f = re4Var;
        this.j = -1L;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
