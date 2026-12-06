// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pa extends zh0 {
    public final pc3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final ys5 p;
    public final mob q;
    public float r;
    public int s;
    public int t;
    public long u;
    public wq6 v;

    public pa(l9c l9cVar, int[] iArr, pc3 pc3Var, long j, long j2, long j3, ys5 ys5Var) {
        super(0, l9cVar, iArr);
        if (j3 < j) {
            vnd.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = pc3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = ys5.q(ys5Var);
        this.q = mob.a;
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
            vs5 vs5Var = (vs5) arrayList.get(i);
            if (vs5Var != null) {
                vs5Var.c(new oa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            wq6 wq6Var = (wq6) sye.b(list);
            long j = wq6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = wq6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // j94
    public final void b(long j, long j2, long j3, List list, xq6[] xq6VarArr) {
        long y;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= xq6VarArr.length || !xq6VarArr[i].next()) {
            int length = xq6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    y = y(list);
                    break;
                }
                xq6 xq6Var = xq6VarArr[i2];
                if (xq6Var.next()) {
                    y = xq6Var.h() - xq6Var.a();
                    break;
                }
                i2++;
            }
        } else {
            xq6 xq6Var2 = xq6VarArr[this.s];
            y = xq6Var2.h() - xq6Var2.a();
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
        int e = list.isEmpty() ? -1 : e(((wq6) sye.b(list)).d);
        if (e != -1) {
            i3 = ((wq6) sye.b(list)).e;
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

    @Override // j94
    public final int d() {
        return this.s;
    }

    @Override // zh0, j94
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // zh0, j94
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((wq6) sye.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (wq6) sye.b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = dkc.H(((wq6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            or4 or4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                wq6 wq6Var = (wq6) list.get(i3);
                or4 or4Var2 = wq6Var.d;
                if (dkc.H(wq6Var.h - j, this.r) >= j3 && or4Var2.k < or4Var.k && (i = or4Var2.B) != -1 && i <= this.m && (i2 = or4Var2.A) != -1 && i2 <= this.l && i < or4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // zh0, j94
    public final void l() {
        this.v = null;
    }

    @Override // j94
    public final int o() {
        return this.t;
    }

    @Override // zh0, j94
    public final void q(float f) {
        this.r = f;
    }

    @Override // j94
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        or4[] or4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            or4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                or4 or4Var = or4VarArr[i3];
                int max = Math.max(or4Var.A, or4Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    or4 or4Var2 = or4VarArr[num.intValue()];
                    boolean z = or4Var2.o;
                    if ((!z || or4Var.o) && ((!z && or4Var.o) || or4Var.k < or4Var2.k)) {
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
                if (or4VarArr[intValue].o) {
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
            or4 or4Var3 = or4VarArr[i2];
            int i7 = or4Var3.k;
            if (or4Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        ys5 ys5Var = this.p;
        if (ys5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < ys5Var.size() - 1 && ((oa) ys5Var.get(i)).a < b) {
            i++;
        }
        oa oaVar = (oa) ys5Var.get(i - 1);
        oa oaVar2 = (oa) ys5Var.get(i);
        long j2 = oaVar.a;
        float f = (b - j2) / (oaVar2.a - j2);
        return oaVar.b + ((long) (f * (oaVar2.b - r0)));
    }
}
