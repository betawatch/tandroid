// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class na extends uh0 {
    public final lc3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final ks5 p;
    public final rmb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public fq6 v;

    public na(r7c r7cVar, int[] iArr, lc3 lc3Var, long j, long j2, long j3, ks5 ks5Var) {
        super(0, r7cVar, iArr);
        if (j3 < j) {
            amd.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = lc3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = ks5.q(ks5Var);
        this.q = rmb.a;
        this.r = 1.0f;
        this.t = 0;
        this.u = -9223372036854775807L;
    }

    public static void v(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hs5 hs5Var = (hs5) arrayList.get(i);
            if (hs5Var != null) {
                hs5Var.c(new ma(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            fq6 fq6Var = (fq6) xwe.b(list);
            long j = fq6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = fq6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // g94
    public final void b(long j, long j2, long j3, List list, gq6[] gq6VarArr) {
        long y;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= gq6VarArr.length || !gq6VarArr[i].next()) {
            int length = gq6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    y = y(list);
                    break;
                }
                gq6 gq6Var = gq6VarArr[i2];
                if (gq6Var.next()) {
                    y = gq6Var.i() - gq6Var.a();
                    break;
                }
                i2++;
            }
        } else {
            gq6 gq6Var2 = gq6VarArr[this.s];
            y = gq6Var2.i() - gq6Var2.a();
        }
        long j4 = y;
        long x = x(j4);
        int i3 = this.t;
        if (i3 == 0) {
            this.t = 1;
            this.s = w(elapsedRealtime, 0, x);
            return;
        }
        int i4 = this.s;
        int e = list.isEmpty() ? -1 : e(((fq6) xwe.b(list)).d);
        if (e != -1) {
            i3 = ((fq6) xwe.b(list)).e;
            i4 = e;
        }
        int w = w(elapsedRealtime, 1, x);
        if (w != i4 && !a(i4, elapsedRealtime)) {
            long j5 = this.i;
            if (j3 != -9223372036854775807L) {
                if (j4 != -9223372036854775807L) {
                    j3 -= j4;
                }
                j5 = Math.min((long) (j3 * this.o), j5);
            }
            if ((w < i4 && j2 < j5) || (w > i4 && j2 >= this.j)) {
                w = i4;
            }
        }
        if (w != i4) {
            i3 = 3;
        }
        this.t = i3;
        this.s = w;
    }

    @Override // g94
    public final int d() {
        return this.s;
    }

    @Override // uh0, g94
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // uh0, g94
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((fq6) xwe.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (fq6) xwe.b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = hic.H(((fq6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            er4 er4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                fq6 fq6Var = (fq6) list.get(i3);
                er4 er4Var2 = fq6Var.d;
                if (hic.H(fq6Var.h - j, this.r) >= j3 && er4Var2.k < er4Var.k && (i = er4Var2.B) != -1 && i <= this.m && (i2 = er4Var2.A) != -1 && i2 <= this.l && i < er4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // uh0, g94
    public final void l() {
        this.v = null;
    }

    @Override // g94
    public final int o() {
        return this.t;
    }

    @Override // uh0, g94
    public final void q(float f) {
        this.r = f;
    }

    @Override // g94
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        er4[] er4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            er4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                er4 er4Var = er4VarArr[i3];
                int max = Math.max(er4Var.A, er4Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    er4 er4Var2 = er4VarArr[num.intValue()];
                    boolean z = er4Var2.o;
                    if ((!z || er4Var.o) && ((!z && er4Var.o) || er4Var.k < er4Var2.k)) {
                        hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                        arrayList.remove(num);
                        arrayList.add(Integer.valueOf(i3));
                    }
                } else {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                }
            }
            i3++;
        }
        if (i == 0) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                int intValue = ((Integer) obj).intValue();
                if (er4VarArr[intValue].o) {
                    return intValue;
                }
            }
        }
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            i2 = ((Integer) obj2).intValue();
            er4 er4Var3 = er4VarArr[i2];
            int i7 = er4Var3.k;
            if (er4Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        ks5 ks5Var = this.p;
        if (ks5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < ks5Var.size() - 1 && ((ma) ks5Var.get(i)).a < b) {
            i++;
        }
        ma maVar = (ma) ks5Var.get(i - 1);
        ma maVar2 = (ma) ks5Var.get(i);
        long j2 = maVar.a;
        float f = (b - j2) / (maVar2.a - j2);
        return maVar.b + ((long) (f * (maVar2.b - r0)));
    }
}
