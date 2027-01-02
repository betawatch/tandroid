// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class le0 implements e84 {
    public final r18 a;
    public final ke0 b;
    public final boolean c;
    public final cri d;
    public byte e;
    public g84 f;
    public me0 g;
    public long h;
    public hh2[] i;
    public long j;
    public hh2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public le0(int i, cri criVar) {
        this.d = criVar;
        this.c = (i & 1) == 0;
        this.a = new r18(12);
        this.b = new ke0();
        this.f = new cj2((byte) 24);
        this.i = new hh2[0];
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
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        boolean z;
        hh2 hh2Var;
        int i;
        long j;
        int i2;
        int i3;
        hh2 hh2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((ab3) f84Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                y21Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                hh2 hh2Var3 = null;
                ke0 ke0Var = this.b;
                int i6 = 2;
                r18 r18Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(f84Var)) {
                            throw u18.a("AVI Header List not found", null);
                        }
                        ((ab3) f84Var).h(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((ab3) f84Var).f(r18Var.a, 0, 12, false);
                        r18Var.N(0);
                        ke0Var.a = r18Var.o();
                        ke0Var.b = r18Var.o();
                        ke0Var.c = 0;
                        if (ke0Var.a != 1414744396) {
                            throw u18.a("LIST expected, found: " + ke0Var.a, null);
                        }
                        int o = r18Var.o();
                        ke0Var.c = o;
                        if (o == 1819436136) {
                            this.l = ke0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw u18.a("hdrl expected, found: " + ke0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        r18 r18Var2 = new r18(i7);
                        ((ab3) f84Var).f(r18Var2.a, 0, i7, false);
                        n86 b2 = n86.b(1819436136, r18Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw u18.a("Unexpected header list type " + i8, null);
                        }
                        me0 me0Var = (me0) b2.a(me0.class);
                        if (me0Var == null) {
                            throw u18.a("AviHeader not found", null);
                        }
                        this.g = me0Var;
                        this.h = me0Var.c * me0Var.a;
                        ArrayList arrayList = new ArrayList();
                        sn4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            ie0 ie0Var = (ie0) listIterator.next();
                            if (ie0Var.getType() == 1819440243) {
                                n86 n86Var = (n86) ie0Var;
                                int i10 = i9 + 1;
                                ne0 ne0Var = (ne0) n86Var.a(ne0.class);
                                z9b z9bVar = (z9b) n86Var.a(z9b.class);
                                if (ne0Var == null) {
                                    dog.g("AviExtractor", "Missing Stream Header");
                                } else if (z9bVar == null) {
                                    dog.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = ne0Var.c;
                                    String str = ojf.a;
                                    long g0 = ojf.g0(ne0Var.d, ne0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    wo4 wo4Var = z9bVar.a;
                                    vo4 a = wo4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = ne0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    bab babVar = (bab) n86Var.a(bab.class);
                                    if (babVar != null) {
                                        a.b = babVar.a;
                                    }
                                    int h = ch7.h(wo4Var.t);
                                    if (h == 1 || h == i6) {
                                        p8f D1 = this.f.D1(i9, h);
                                        wo4 wo4Var2 = new wo4(a);
                                        D1.g(wo4Var2);
                                        D1.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        hh2Var = new hh2(i9, ne0Var, D1, ch7.a(wo4Var2.t, wo4Var2.l));
                                        if (hh2Var != null) {
                                            arrayList.add(hh2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                hh2Var = null;
                                if (hh2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (hh2[]) arrayList.toArray(new hh2[i12]);
                        this.f.J0();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((ab3) f84Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((ab3) f84Var).j(r18Var.a, 0, 12, false);
                        ab3 ab3Var = (ab3) f84Var;
                        ab3Var.f = 0;
                        r18Var.N(0);
                        ke0Var.a = r18Var.o();
                        ke0Var.b = r18Var.o();
                        ke0Var.c = 0;
                        int o2 = r18Var.o();
                        int i13 = ke0Var.a;
                        if (i13 == 1179011410) {
                            ab3Var.h(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = ab3Var.d + ke0Var.b + 8;
                            return 0;
                        }
                        long j6 = ab3Var.d;
                        this.m = j6;
                        this.n = j6 + ke0Var.b + 8;
                        if (!this.p) {
                            me0 me0Var2 = this.g;
                            me0Var2.getClass();
                            if ((me0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.I1(new je0(this.h));
                            this.p = true;
                        }
                        this.j = ab3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((ab3) f84Var).f(r18Var.a, 0, 8, false);
                        r18Var.N(0);
                        int o3 = r18Var.o();
                        int o4 = r18Var.o();
                        if (o3 != 829973609) {
                            this.j = ((ab3) f84Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        r18 r18Var3 = new r18(this.o);
                        ((ab3) f84Var).f(r18Var3.a, 0, this.o, false);
                        if (r18Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = r18Var3.b;
                            r18Var3.O(8);
                            long o5 = r18Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            r18Var3.N(i14);
                        }
                        while (r18Var3.a() >= 16) {
                            int o6 = r18Var3.o();
                            int o7 = r18Var3.o();
                            long o8 = r18Var3.o() + j;
                            r18Var3.O(i5);
                            hh2[] hh2VarArr = this.i;
                            int length = hh2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    hh2Var2 = hh2VarArr[i3];
                                    i3 = (hh2Var2.c == o6 || hh2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    hh2Var2 = null;
                                }
                            }
                            if (hh2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (hh2Var2.m == -1) {
                                    hh2Var2.m = o8;
                                }
                                if (z2 || hh2Var2.f) {
                                    int i15 = hh2Var2.l;
                                    int[] iArr = hh2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = hh2Var2.n;
                                        hh2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = hh2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        hh2Var2.o = iArr;
                                    }
                                    long[] jArr2 = hh2Var2.n;
                                    int i16 = hh2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = hh2Var2.k;
                                    hh2Var2.l = i16 + 1;
                                }
                                hh2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (hh2 hh2Var4 : this.i) {
                            hh2Var4.n = Arrays.copyOf(hh2Var4.n, hh2Var4.l);
                            hh2Var4.o = Arrays.copyOf(hh2Var4.o, hh2Var4.l);
                            if (hh2Var4.f && hh2Var4.a.f != 0 && (i2 = hh2Var4.l) > 0) {
                                hh2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        g84 g84Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            g84Var.I1(new je0(j8));
                        } else {
                            g84Var.I1(new je0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((ab3) f84Var).d >= this.n) {
                            return -1;
                        }
                        hh2 hh2Var5 = this.k;
                        if (hh2Var5 != null) {
                            p8f p8fVar = hh2Var5.b;
                            int i17 = hh2Var5.i;
                            int f = i17 - p8fVar.f(f84Var, i17, false);
                            hh2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (hh2Var5.h > 0) {
                                    int i18 = hh2Var5.j;
                                    p8fVar.a((hh2Var5.e * i18) / hh2Var5.g, (hh2Var5.f || Arrays.binarySearch(hh2Var5.o, i18) >= 0) ? 1 : 0, hh2Var5.h, 0, null);
                                }
                                hh2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        ab3 ab3Var2 = (ab3) f84Var;
                        if ((ab3Var2.d & 1) == 1) {
                            ab3Var2.h(1, false);
                        }
                        ab3Var2.j(r18Var.a, 0, 12, false);
                        r18Var.N(0);
                        int o9 = r18Var.o();
                        if (o9 == 1414744396) {
                            r18Var.N(8);
                            ab3Var2.h(r18Var.o() == 1769369453 ? 12 : 8, false);
                            ab3Var2.f = 0;
                            return 0;
                        }
                        int o10 = r18Var.o();
                        if (o9 == 1263424842) {
                            this.j = ab3Var2.d + o10 + 8;
                            return 0;
                        }
                        ab3Var2.h(8, false);
                        ab3Var2.f = 0;
                        for (hh2 hh2Var6 : this.i) {
                            if (hh2Var6.c == o9 || hh2Var6.d == o9) {
                                hh2Var3 = hh2Var6;
                                if (hh2Var3 != null) {
                                    this.j = ab3Var2.d + o10;
                                    return 0;
                                }
                                hh2Var3.h = o10;
                                hh2Var3.i = o10;
                                this.k = hh2Var3;
                                return 0;
                            }
                        }
                        if (hh2Var3 != null) {
                        }
                        break;
                    default:
                        g65.i();
                        return 0;
                }
            } else {
                ((ab3) f84Var).h((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        r18 r18Var = this.a;
        ((ab3) f84Var).j(r18Var.a, 0, 12, false);
        r18Var.N(0);
        if (r18Var.o() == 1179011410) {
            r18Var.O(4);
            if (r18Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (hh2 hh2Var : this.i) {
            if (hh2Var.l == 0) {
                hh2Var.j = 0;
            } else {
                hh2Var.j = hh2Var.o[ojf.f(hh2Var.n, j, true)];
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

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.e = (byte) 0;
        if (this.c) {
            g84Var = new mi4(g84Var, this.d);
        }
        this.f = g84Var;
        this.j = -1L;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
