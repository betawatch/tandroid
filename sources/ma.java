// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ma extends gh0 {
    public final rb3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final or5 p;
    public final ylb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public kp6 v;

    public ma(y6c y6cVar, int[] iArr, rb3 rb3Var, long j, long j2, long j3, or5 or5Var) {
        super(0, y6cVar, iArr);
        if (j3 < j) {
            bld.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = rb3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = or5.q(or5Var);
        this.q = ylb.a;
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
            lr5 lr5Var = (lr5) arrayList.get(i);
            if (lr5Var != null) {
                lr5Var.c(new la(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            kp6 kp6Var = (kp6) awe.b(list);
            long j = kp6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = kp6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // k84
    public final void b(long j, long j2, long j3, List list, lp6[] lp6VarArr) {
        long y;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= lp6VarArr.length || !lp6VarArr[i].next()) {
            int length = lp6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    y = y(list);
                    break;
                }
                lp6 lp6Var = lp6VarArr[i2];
                if (lp6Var.next()) {
                    y = lp6Var.i() - lp6Var.a();
                    break;
                }
                i2++;
            }
        } else {
            lp6 lp6Var2 = lp6VarArr[this.s];
            y = lp6Var2.i() - lp6Var2.a();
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
        int e = list.isEmpty() ? -1 : e(((kp6) awe.b(list)).d);
        if (e != -1) {
            i3 = ((kp6) awe.b(list)).e;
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

    @Override // k84
    public final int d() {
        return this.s;
    }

    @Override // gh0, k84
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // gh0, k84
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((kp6) awe.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (kp6) awe.b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = mhc.H(((kp6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            jq4 jq4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                kp6 kp6Var = (kp6) list.get(i3);
                jq4 jq4Var2 = kp6Var.d;
                if (mhc.H(kp6Var.h - j, this.r) >= j3 && jq4Var2.k < jq4Var.k && (i = jq4Var2.B) != -1 && i <= this.m && (i2 = jq4Var2.A) != -1 && i2 <= this.l && i < jq4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // gh0, k84
    public final void l() {
        this.v = null;
    }

    @Override // k84
    public final int o() {
        return this.t;
    }

    @Override // gh0, k84
    public final void q(float f) {
        this.r = f;
    }

    @Override // k84
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        jq4[] jq4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            jq4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                jq4 jq4Var = jq4VarArr[i3];
                int max = Math.max(jq4Var.A, jq4Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    jq4 jq4Var2 = jq4VarArr[num.intValue()];
                    boolean z = jq4Var2.o;
                    if ((!z || jq4Var.o) && ((!z && jq4Var.o) || jq4Var.k < jq4Var2.k)) {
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
                if (jq4VarArr[intValue].o) {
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
            jq4 jq4Var3 = jq4VarArr[i2];
            int i7 = jq4Var3.k;
            if (jq4Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        or5 or5Var = this.p;
        if (or5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < or5Var.size() - 1 && ((la) or5Var.get(i)).a < b) {
            i++;
        }
        la laVar = (la) or5Var.get(i - 1);
        la laVar2 = (la) or5Var.get(i);
        long j2 = laVar.a;
        float f = (b - j2) / (laVar2.a - j2);
        return laVar.b + ((long) (f * (laVar2.b - r0)));
    }
}
