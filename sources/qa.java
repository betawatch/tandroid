// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qa extends fi0 {
    public final gd3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final yu5 p;
    public final wqb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public xs6 v;

    public qa(zbc zbcVar, int[] iArr, gd3 gd3Var, long j, long j2, long j3, yu5 yu5Var) {
        super(0, zbcVar, iArr);
        if (j3 < j) {
            jqd.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = gd3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = yu5.q(yu5Var);
        this.q = wqb.a;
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
            vu5 vu5Var = (vu5) arrayList.get(i);
            if (vu5Var != null) {
                vu5Var.c(new pa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            xs6 xs6Var = (xs6) l1f.b(list);
            long j = xs6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = xs6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // ca4
    public final void b(long j, long j2, long j3, List list, ys6[] ys6VarArr) {
        long y;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= ys6VarArr.length || !ys6VarArr[i].next()) {
            int length = ys6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    y = y(list);
                    break;
                }
                ys6 ys6Var = ys6VarArr[i2];
                if (ys6Var.next()) {
                    y = ys6Var.d() - ys6Var.a();
                    break;
                }
                i2++;
            }
        } else {
            ys6 ys6Var2 = ys6VarArr[this.s];
            y = ys6Var2.d() - ys6Var2.a();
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
        int e = list.isEmpty() ? -1 : e(((xs6) l1f.b(list)).d);
        if (e != -1) {
            i3 = ((xs6) l1f.b(list)).e;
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

    @Override // ca4
    public final int d() {
        return this.s;
    }

    @Override // fi0, ca4
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // fi0, ca4
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((xs6) l1f.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (xs6) l1f.b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = nmc.H(((xs6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            hs4 hs4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                xs6 xs6Var = (xs6) list.get(i3);
                hs4 hs4Var2 = xs6Var.d;
                if (nmc.H(xs6Var.h - j, this.r) >= j3 && hs4Var2.k < hs4Var.k && (i = hs4Var2.B) != -1 && i <= this.m && (i2 = hs4Var2.A) != -1 && i2 <= this.l && i < hs4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // fi0, ca4
    public final void l() {
        this.v = null;
    }

    @Override // ca4
    public final int o() {
        return this.t;
    }

    @Override // fi0, ca4
    public final void q(float f) {
        this.r = f;
    }

    @Override // ca4
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        hs4[] hs4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            hs4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                hs4 hs4Var = hs4VarArr[i3];
                int max = Math.max(hs4Var.A, hs4Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    hs4 hs4Var2 = hs4VarArr[num.intValue()];
                    boolean z = hs4Var2.o;
                    if ((!z || hs4Var.o) && ((!z && hs4Var.o) || hs4Var.k < hs4Var2.k)) {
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
                if (hs4VarArr[intValue].o) {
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
            hs4 hs4Var3 = hs4VarArr[i2];
            int i7 = hs4Var3.k;
            if (hs4Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        yu5 yu5Var = this.p;
        if (yu5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < yu5Var.size() - 1 && ((pa) yu5Var.get(i)).a < b) {
            i++;
        }
        pa paVar = (pa) yu5Var.get(i - 1);
        pa paVar2 = (pa) yu5Var.get(i);
        long j2 = paVar.a;
        float f = (b - j2) / (paVar2.a - j2);
        return paVar.b + ((long) (f * (paVar2.b - r0)));
    }
}
