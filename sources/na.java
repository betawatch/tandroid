// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class na extends wg0 {
    public final xa3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final sq5 p;
    public final skb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public mo6 v;

    public na(r5c r5cVar, int[] iArr, xa3 xa3Var, long j, long j2, long j3, sq5 sq5Var) {
        super(0, r5cVar, iArr);
        if (j3 < j) {
            xjd.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = xa3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = sq5.q(sq5Var);
        this.q = skb.a;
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
            pq5 pq5Var = (pq5) arrayList.get(i);
            if (pq5Var != null) {
                pq5Var.c(new ma(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            mo6 mo6Var = (mo6) wue.b(list);
            long j = mo6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = mo6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // p74
    public final void b(long j, long j2, long j3, List list, no6[] no6VarArr) {
        long y;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= no6VarArr.length || !no6VarArr[i].next()) {
            int length = no6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    y = y(list);
                    break;
                }
                no6 no6Var = no6VarArr[i2];
                if (no6Var.next()) {
                    y = no6Var.g() - no6Var.a();
                    break;
                }
                i2++;
            }
        } else {
            no6 no6Var2 = no6VarArr[this.s];
            y = no6Var2.g() - no6Var2.a();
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
        int e = list.isEmpty() ? -1 : e(((mo6) wue.b(list)).d);
        if (e != -1) {
            i3 = ((mo6) wue.b(list)).e;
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

    @Override // p74
    public final int d() {
        return this.s;
    }

    @Override // wg0, p74
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // wg0, p74
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((mo6) wue.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (mo6) wue.b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = egc.H(((mo6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            np4 np4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                mo6 mo6Var = (mo6) list.get(i3);
                np4 np4Var2 = mo6Var.d;
                if (egc.H(mo6Var.h - j, this.r) >= j3 && np4Var2.k < np4Var.k && (i = np4Var2.B) != -1 && i <= this.m && (i2 = np4Var2.A) != -1 && i2 <= this.l && i < np4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // wg0, p74
    public final void l() {
        this.v = null;
    }

    @Override // p74
    public final int o() {
        return this.t;
    }

    @Override // wg0, p74
    public final void q(float f) {
        this.r = f;
    }

    @Override // p74
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        np4[] np4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            np4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                np4 np4Var = np4VarArr[i3];
                int max = Math.max(np4Var.A, np4Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    np4 np4Var2 = np4VarArr[num.intValue()];
                    boolean z = np4Var2.o;
                    if ((!z || np4Var.o) && ((!z && np4Var.o) || np4Var.k < np4Var2.k)) {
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
                if (np4VarArr[intValue].o) {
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
            np4 np4Var3 = np4VarArr[i2];
            int i7 = np4Var3.k;
            if (np4Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        sq5 sq5Var = this.p;
        if (sq5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < sq5Var.size() - 1 && ((ma) sq5Var.get(i)).a < b) {
            i++;
        }
        ma maVar = (ma) sq5Var.get(i - 1);
        ma maVar2 = (ma) sq5Var.get(i);
        long j2 = maVar.a;
        float f = (b - j2) / (maVar2.a - j2);
        return maVar.b + ((long) (f * (maVar2.b - r0)));
    }
}
