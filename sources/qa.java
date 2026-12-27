// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qa extends oj0 {
    public final pf3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final r06 p;
    public final rzb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public kz6 v;

    public qa(i4e i4eVar, int[] iArr, pf3 pf3Var, r06 r06Var) {
        super(0, i4eVar, iArr);
        this.h = pf3Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = r06.q(r06Var);
        this.q = rzb.a;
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
            p06 p06Var = (p06) arrayList.get(i);
            if (p06Var != null) {
                p06Var.c(new pa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            kz6 kz6Var = (kz6) hxg.c(list);
            long j = kz6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = kz6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // fe4
    public final void b(long j, long j2, long j3, List list, lz6[] lz6VarArr) {
        long y;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= lz6VarArr.length || !lz6VarArr[i].next()) {
            int length = lz6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    y = y(list);
                    break;
                }
                lz6 lz6Var = lz6VarArr[i2];
                if (lz6Var.next()) {
                    y = lz6Var.i0() - lz6Var.y();
                    break;
                }
                i2++;
            }
        } else {
            lz6 lz6Var2 = lz6VarArr[this.s];
            y = lz6Var2.i0() - lz6Var2.y();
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
        int e = list.isEmpty() ? -1 : e(((kz6) hxg.c(list)).d);
        if (e != -1) {
            i3 = ((kz6) hxg.c(list)).e;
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

    @Override // fe4
    public final int d() {
        return this.s;
    }

    @Override // oj0, fe4
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // oj0, fe4
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((kz6) hxg.c(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (kz6) hxg.c(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long J = ufe.J(((kz6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (J >= j3) {
            bx4 bx4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                kz6 kz6Var = (kz6) list.get(i3);
                bx4 bx4Var2 = kz6Var.d;
                if (ufe.J(kz6Var.h - j, this.r) >= j3 && bx4Var2.k < bx4Var.k && (i = bx4Var2.B) != -1 && i <= this.m && (i2 = bx4Var2.A) != -1 && i2 <= this.l && i < bx4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // oj0, fe4
    public final void l() {
        this.v = null;
    }

    @Override // fe4
    public final int o() {
        return this.t;
    }

    @Override // oj0, fe4
    public final void q(float f) {
        this.r = f;
    }

    @Override // fe4
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        bx4[] bx4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            bx4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                bx4 bx4Var = bx4VarArr[i3];
                int max = Math.max(bx4Var.A, bx4Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    bx4 bx4Var2 = bx4VarArr[num.intValue()];
                    boolean z = bx4Var2.o;
                    if ((!z || bx4Var.o) && ((!z && bx4Var.o) || bx4Var.k < bx4Var2.k)) {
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
                if (bx4VarArr[intValue].o) {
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
            bx4 bx4Var3 = bx4VarArr[i2];
            int i7 = bx4Var3.k;
            if (bx4Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        r06 r06Var = this.p;
        if (r06Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < r06Var.size() - 1 && ((pa) r06Var.get(i)).a < b) {
            i++;
        }
        pa paVar = (pa) r06Var.get(i - 1);
        pa paVar2 = (pa) r06Var.get(i);
        long j2 = paVar.a;
        float f = (b - j2) / (paVar2.a - j2);
        return paVar.b + ((long) (f * (paVar2.b - r0)));
    }
}
