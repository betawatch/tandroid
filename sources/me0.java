// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class me0 implements w94 {
    public final h48 a;
    public final le0 b;
    public final boolean c;
    public final jri d;
    public byte e;
    public y94 f;
    public ne0 g;
    public long h;
    public di2[] i;
    public long j;
    public di2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public me0(int i, jri jriVar) {
        this.d = jriVar;
        this.c = (i & 1) == 0;
        this.a = new h48(12);
        this.b = new le0();
        this.f = new yj2((byte) 24);
        this.i = new di2[0];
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
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
        boolean z;
        di2 di2Var;
        int i;
        long j;
        int i2;
        int i3;
        di2 di2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((ec3) x94Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                d31Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                di2 di2Var3 = null;
                le0 le0Var = this.b;
                int i6 = 2;
                h48 h48Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(x94Var)) {
                            throw k48.a("AVI Header List not found", null);
                        }
                        ((ec3) x94Var).j(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((ec3) x94Var).e(h48Var.a, 0, 12, false);
                        h48Var.N(0);
                        le0Var.a = h48Var.o();
                        le0Var.b = h48Var.o();
                        le0Var.c = 0;
                        if (le0Var.a != 1414744396) {
                            throw k48.a("LIST expected, found: " + le0Var.a, null);
                        }
                        int o = h48Var.o();
                        le0Var.c = o;
                        if (o == 1819436136) {
                            this.l = le0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw k48.a("hdrl expected, found: " + le0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        h48 h48Var2 = new h48(i7);
                        ((ec3) x94Var).e(h48Var2.a, 0, i7, false);
                        qa6 b2 = qa6.b(1819436136, h48Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw k48.a("Unexpected header list type " + i8, null);
                        }
                        ne0 ne0Var = (ne0) b2.a(ne0.class);
                        if (ne0Var == null) {
                            throw k48.a("AviHeader not found", null);
                        }
                        this.g = ne0Var;
                        this.h = ne0Var.c * ne0Var.a;
                        ArrayList arrayList = new ArrayList();
                        mp4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            je0 je0Var = (je0) listIterator.next();
                            if (je0Var.getType() == 1819440243) {
                                qa6 qa6Var = (qa6) je0Var;
                                int i10 = i9 + 1;
                                oe0 oe0Var = (oe0) qa6Var.a(oe0.class);
                                ifb ifbVar = (ifb) qa6Var.a(ifb.class);
                                if (oe0Var == null) {
                                    log.g("AviExtractor", "Missing Stream Header");
                                } else if (ifbVar == null) {
                                    log.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = oe0Var.c;
                                    String str = pjf.a;
                                    long g0 = pjf.g0(oe0Var.d, oe0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    qq4 qq4Var = ifbVar.a;
                                    pq4 a = qq4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = oe0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    kfb kfbVar = (kfb) qa6Var.a(kfb.class);
                                    if (kfbVar != null) {
                                        a.b = kfbVar.a;
                                    }
                                    int h = rj7.h(qq4Var.t);
                                    if (h == 1 || h == i6) {
                                        m8f D1 = this.f.D1(i9, h);
                                        qq4 qq4Var2 = new qq4(a);
                                        D1.g(qq4Var2);
                                        D1.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        di2Var = new di2(i9, oe0Var, D1, rj7.a(qq4Var2.t, qq4Var2.l));
                                        if (di2Var != null) {
                                            arrayList.add(di2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                di2Var = null;
                                if (di2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (di2[]) arrayList.toArray(new di2[i12]);
                        this.f.O0();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((ec3) x94Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((ec3) x94Var).f(h48Var.a, 0, 12, false);
                        ec3 ec3Var = (ec3) x94Var;
                        ec3Var.f = 0;
                        h48Var.N(0);
                        le0Var.a = h48Var.o();
                        le0Var.b = h48Var.o();
                        le0Var.c = 0;
                        int o2 = h48Var.o();
                        int i13 = le0Var.a;
                        if (i13 == 1179011410) {
                            ec3Var.j(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = ec3Var.d + le0Var.b + 8;
                            return 0;
                        }
                        long j6 = ec3Var.d;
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
                        this.j = ec3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((ec3) x94Var).e(h48Var.a, 0, 8, false);
                        h48Var.N(0);
                        int o3 = h48Var.o();
                        int o4 = h48Var.o();
                        if (o3 != 829973609) {
                            this.j = ((ec3) x94Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        h48 h48Var3 = new h48(this.o);
                        ((ec3) x94Var).e(h48Var3.a, 0, this.o, false);
                        if (h48Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = h48Var3.b;
                            h48Var3.O(8);
                            long o5 = h48Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            h48Var3.N(i14);
                        }
                        while (h48Var3.a() >= 16) {
                            int o6 = h48Var3.o();
                            int o7 = h48Var3.o();
                            long o8 = h48Var3.o() + j;
                            h48Var3.O(i5);
                            di2[] di2VarArr = this.i;
                            int length = di2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    di2Var2 = di2VarArr[i3];
                                    i3 = (di2Var2.c == o6 || di2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    di2Var2 = null;
                                }
                            }
                            if (di2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (di2Var2.m == -1) {
                                    di2Var2.m = o8;
                                }
                                if (z2 || di2Var2.f) {
                                    int i15 = di2Var2.l;
                                    int[] iArr = di2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = di2Var2.n;
                                        di2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = di2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        di2Var2.o = iArr;
                                    }
                                    long[] jArr2 = di2Var2.n;
                                    int i16 = di2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = di2Var2.k;
                                    di2Var2.l = i16 + 1;
                                }
                                di2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (di2 di2Var4 : this.i) {
                            di2Var4.n = Arrays.copyOf(di2Var4.n, di2Var4.l);
                            di2Var4.o = Arrays.copyOf(di2Var4.o, di2Var4.l);
                            if (di2Var4.f && di2Var4.a.f != 0 && (i2 = di2Var4.l) > 0) {
                                di2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        y94 y94Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            y94Var.S1(new ke0(j8));
                        } else {
                            y94Var.S1(new ke0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((ec3) x94Var).d >= this.n) {
                            return -1;
                        }
                        di2 di2Var5 = this.k;
                        if (di2Var5 != null) {
                            m8f m8fVar = di2Var5.b;
                            int i17 = di2Var5.i;
                            int f = i17 - m8fVar.f(x94Var, i17, false);
                            di2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (di2Var5.h > 0) {
                                    int i18 = di2Var5.j;
                                    m8fVar.a((di2Var5.e * i18) / di2Var5.g, (di2Var5.f || Arrays.binarySearch(di2Var5.o, i18) >= 0) ? 1 : 0, di2Var5.h, 0, null);
                                }
                                di2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        ec3 ec3Var2 = (ec3) x94Var;
                        if ((ec3Var2.d & 1) == 1) {
                            ec3Var2.j(1, false);
                        }
                        ec3Var2.f(h48Var.a, 0, 12, false);
                        h48Var.N(0);
                        int o9 = h48Var.o();
                        if (o9 == 1414744396) {
                            h48Var.N(8);
                            ec3Var2.j(h48Var.o() == 1769369453 ? 12 : 8, false);
                            ec3Var2.f = 0;
                            return 0;
                        }
                        int o10 = h48Var.o();
                        if (o9 == 1263424842) {
                            this.j = ec3Var2.d + o10 + 8;
                            return 0;
                        }
                        ec3Var2.j(8, false);
                        ec3Var2.f = 0;
                        for (di2 di2Var6 : this.i) {
                            if (di2Var6.c == o9 || di2Var6.d == o9) {
                                di2Var3 = di2Var6;
                                if (di2Var3 != null) {
                                    this.j = ec3Var2.d + o10;
                                    return 0;
                                }
                                di2Var3.h = o10;
                                di2Var3.i = o10;
                                this.k = di2Var3;
                                return 0;
                            }
                        }
                        if (di2Var3 != null) {
                        }
                        break;
                    default:
                        c85.i();
                        return 0;
                }
            } else {
                ((ec3) x94Var).j((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        h48 h48Var = this.a;
        ((ec3) x94Var).f(h48Var.a, 0, 12, false);
        h48Var.N(0);
        if (h48Var.o() == 1179011410) {
            h48Var.O(4);
            if (h48Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // w94
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (di2 di2Var : this.i) {
            if (di2Var.l == 0) {
                di2Var.j = 0;
            } else {
                di2Var.j = di2Var.o[pjf.f(di2Var.n, j, true)];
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

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.e = (byte) 0;
        if (this.c) {
            y94Var = new gk4(y94Var, this.d);
        }
        this.f = y94Var;
        this.j = -1L;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
