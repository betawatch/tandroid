// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sc0 implements n84 {
    public final b08 a;
    public final rc0 b;
    public final boolean c;
    public final rlf d;
    public byte e;
    public p84 f;
    public tc0 g;
    public long h;
    public ci2[] i;
    public long j;
    public ci2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public sc0(int i, rlf rlfVar) {
        this.d = rlfVar;
        this.c = (i & 1) == 0;
        this.a = new b08(12);
        this.b = new rc0();
        this.f = new cdf((byte) 22);
        this.i = new ci2[0];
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
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
        boolean z;
        ci2 ci2Var;
        int i;
        long j;
        int i2;
        int i3;
        ci2 ci2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((lb3) o84Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                w11Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                ci2 ci2Var3 = null;
                rc0 rc0Var = this.b;
                int i6 = 2;
                b08 b08Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(o84Var)) {
                            throw e08.a("AVI Header List not found", null);
                        }
                        ((lb3) o84Var).m(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((lb3) o84Var).c(b08Var.a, 0, 12, false);
                        b08Var.N(0);
                        rc0Var.a = b08Var.o();
                        rc0Var.b = b08Var.o();
                        rc0Var.c = 0;
                        if (rc0Var.a != 1414744396) {
                            throw e08.a("LIST expected, found: " + rc0Var.a, null);
                        }
                        int o = b08Var.o();
                        rc0Var.c = o;
                        if (o == 1819436136) {
                            this.l = rc0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw e08.a("hdrl expected, found: " + rc0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        b08 b08Var2 = new b08(i7);
                        ((lb3) o84Var).c(b08Var2.a, 0, i7, false);
                        i86 b2 = i86.b(1819436136, b08Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw e08.a("Unexpected header list type " + i8, null);
                        }
                        tc0 tc0Var = (tc0) b2.a(tc0.class);
                        if (tc0Var == null) {
                            throw e08.a("AviHeader not found", null);
                        }
                        this.g = tc0Var;
                        this.h = tc0Var.c * tc0Var.a;
                        ArrayList arrayList = new ArrayList();
                        mp5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            pc0 pc0Var = (pc0) listIterator.next();
                            if (pc0Var.getType() == 1819440243) {
                                i86 i86Var = (i86) pc0Var;
                                int i10 = i9 + 1;
                                uc0 uc0Var = (uc0) i86Var.a(uc0.class);
                                ifb ifbVar = (ifb) i86Var.a(ifb.class);
                                if (uc0Var == null) {
                                    bid.f("AviExtractor", "Missing Stream Header");
                                } else if (ifbVar == null) {
                                    bid.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = uc0Var.c;
                                    String str = xec.a;
                                    long b0 = xec.b0(uc0Var.d, uc0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    ip4 ip4Var = ifbVar.a;
                                    hp4 a = ip4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = uc0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    kfb kfbVar = (kfb) i86Var.a(kfb.class);
                                    if (kfbVar != null) {
                                        a.b = kfbVar.a;
                                    }
                                    int h = lh7.h(ip4Var.t);
                                    if (h == 1 || h == i6) {
                                        o4c e0 = this.f.e0(i9, h);
                                        ip4 ip4Var2 = new ip4(a);
                                        e0.g(ip4Var2);
                                        e0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        ci2Var = new ci2(i9, uc0Var, e0, lh7.a(ip4Var2.t, ip4Var2.l));
                                        if (ci2Var != null) {
                                            arrayList.add(ci2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                ci2Var = null;
                                if (ci2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (ci2[]) arrayList.toArray(new ci2[i12]);
                        this.f.D();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((lb3) o84Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((lb3) o84Var).d(b08Var.a, 0, 12, false);
                        lb3 lb3Var = (lb3) o84Var;
                        lb3Var.f = 0;
                        b08Var.N(0);
                        rc0Var.a = b08Var.o();
                        rc0Var.b = b08Var.o();
                        rc0Var.c = 0;
                        int o2 = b08Var.o();
                        int i13 = rc0Var.a;
                        if (i13 == 1179011410) {
                            lb3Var.m(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = lb3Var.d + rc0Var.b + 8;
                            return 0;
                        }
                        long j6 = lb3Var.d;
                        this.m = j6;
                        this.n = j6 + rc0Var.b + 8;
                        if (!this.p) {
                            tc0 tc0Var2 = this.g;
                            tc0Var2.getClass();
                            if ((tc0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.m0(new qc0(this.h));
                            this.p = true;
                        }
                        this.j = lb3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((lb3) o84Var).c(b08Var.a, 0, 8, false);
                        b08Var.N(0);
                        int o3 = b08Var.o();
                        int o4 = b08Var.o();
                        if (o3 != 829973609) {
                            this.j = ((lb3) o84Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        b08 b08Var3 = new b08(this.o);
                        ((lb3) o84Var).c(b08Var3.a, 0, this.o, false);
                        if (b08Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = b08Var3.b;
                            b08Var3.O(8);
                            long o5 = b08Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            b08Var3.N(i14);
                        }
                        while (b08Var3.a() >= 16) {
                            int o6 = b08Var3.o();
                            int o7 = b08Var3.o();
                            long o8 = b08Var3.o() + j;
                            b08Var3.O(i5);
                            ci2[] ci2VarArr = this.i;
                            int length = ci2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    ci2Var2 = ci2VarArr[i3];
                                    i3 = (ci2Var2.c == o6 || ci2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    ci2Var2 = null;
                                }
                            }
                            if (ci2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (ci2Var2.m == -1) {
                                    ci2Var2.m = o8;
                                }
                                if (z2 || ci2Var2.f) {
                                    int i15 = ci2Var2.l;
                                    int[] iArr = ci2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = ci2Var2.n;
                                        ci2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = ci2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        ci2Var2.o = iArr;
                                    }
                                    long[] jArr2 = ci2Var2.n;
                                    int i16 = ci2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = ci2Var2.k;
                                    ci2Var2.l = i16 + 1;
                                }
                                ci2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (ci2 ci2Var4 : this.i) {
                            ci2Var4.n = Arrays.copyOf(ci2Var4.n, ci2Var4.l);
                            ci2Var4.o = Arrays.copyOf(ci2Var4.o, ci2Var4.l);
                            if (ci2Var4.f && ci2Var4.a.f != 0 && (i2 = ci2Var4.l) > 0) {
                                ci2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        p84 p84Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            p84Var.m0(new qc0(j8));
                        } else {
                            p84Var.m0(new qc0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((lb3) o84Var).d >= this.n) {
                            return -1;
                        }
                        ci2 ci2Var5 = this.k;
                        if (ci2Var5 != null) {
                            o4c o4cVar = ci2Var5.b;
                            int i17 = ci2Var5.i;
                            int f = i17 - o4cVar.f(o84Var, i17, false);
                            ci2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (ci2Var5.h > 0) {
                                    int i18 = ci2Var5.j;
                                    o4cVar.a((ci2Var5.e * i18) / ci2Var5.g, (ci2Var5.f || Arrays.binarySearch(ci2Var5.o, i18) >= 0) ? 1 : 0, ci2Var5.h, 0, null);
                                }
                                ci2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        lb3 lb3Var2 = (lb3) o84Var;
                        if ((lb3Var2.d & 1) == 1) {
                            lb3Var2.m(1, false);
                        }
                        lb3Var2.d(b08Var.a, 0, 12, false);
                        b08Var.N(0);
                        int o9 = b08Var.o();
                        if (o9 == 1414744396) {
                            b08Var.N(8);
                            lb3Var2.m(b08Var.o() == 1769369453 ? 12 : 8, false);
                            lb3Var2.f = 0;
                            return 0;
                        }
                        int o10 = b08Var.o();
                        if (o9 == 1263424842) {
                            this.j = lb3Var2.d + o10 + 8;
                            return 0;
                        }
                        lb3Var2.m(8, false);
                        lb3Var2.f = 0;
                        for (ci2 ci2Var6 : this.i) {
                            if (ci2Var6.c == o9 || ci2Var6.d == o9) {
                                ci2Var3 = ci2Var6;
                                if (ci2Var3 != null) {
                                    this.j = lb3Var2.d + o10;
                                    return 0;
                                }
                                ci2Var3.h = o10;
                                ci2Var3.i = o10;
                                this.k = ci2Var3;
                                return 0;
                            }
                        }
                        if (ci2Var3 != null) {
                        }
                        break;
                    default:
                        kr5.f();
                        return 0;
                }
            } else {
                ((lb3) o84Var).m((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        b08 b08Var = this.a;
        ((lb3) o84Var).d(b08Var.a, 0, 12, false);
        b08Var.N(0);
        if (b08Var.o() == 1179011410) {
            b08Var.O(4);
            if (b08Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // n84
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (ci2 ci2Var : this.i) {
            if (ci2Var.l == 0) {
                ci2Var.j = 0;
            } else {
                ci2Var.j = ci2Var.o[xec.f(ci2Var.n, j, true)];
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

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.e = (byte) 0;
        if (this.c) {
            p84Var = new si4(p84Var, this.d);
        }
        this.f = p84Var;
        this.j = -1L;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
