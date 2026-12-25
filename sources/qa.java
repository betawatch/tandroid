// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qa extends rj0 {
    public final wf3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final x06 p;
    public final yzb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public rz6 v;

    public qa(hlc hlcVar, int[] iArr, wf3 wf3Var, x06 x06Var) {
        super(0, hlcVar, iArr);
        this.h = wf3Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = x06.q(x06Var);
        this.q = yzb.a;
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
            v06 v06Var = (v06) arrayList.get(i);
            if (v06Var != null) {
                v06Var.c(new pa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            rz6 rz6Var = (rz6) sdf.c(list);
            long j = rz6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = rz6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // le4
    public final void b(long j, long j2, long j3, List list, sz6[] sz6VarArr) {
        long y;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= sz6VarArr.length || !sz6VarArr[i].next()) {
            int length = sz6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    y = y(list);
                    break;
                }
                sz6 sz6Var = sz6VarArr[i2];
                if (sz6Var.next()) {
                    y = sz6Var.t0() - sz6Var.B();
                    break;
                }
                i2++;
            }
        } else {
            sz6 sz6Var2 = sz6VarArr[this.s];
            y = sz6Var2.t0() - sz6Var2.B();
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
        int e = list.isEmpty() ? -1 : e(((rz6) sdf.c(list)).d);
        if (e != -1) {
            i3 = ((rz6) sdf.c(list)).e;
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

    @Override // le4
    public final int d() {
        return this.s;
    }

    @Override // rj0, le4
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // rj0, le4
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((rz6) sdf.c(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (rz6) sdf.c(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long J = swc.J(((rz6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (J >= j3) {
            gx4 gx4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                rz6 rz6Var = (rz6) list.get(i3);
                gx4 gx4Var2 = rz6Var.d;
                if (swc.J(rz6Var.h - j, this.r) >= j3 && gx4Var2.k < gx4Var.k && (i = gx4Var2.B) != -1 && i <= this.m && (i2 = gx4Var2.A) != -1 && i2 <= this.l && i < gx4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // rj0, le4
    public final void l() {
        this.v = null;
    }

    @Override // le4
    public final int o() {
        return this.t;
    }

    @Override // rj0, le4
    public final void q(float f) {
        this.r = f;
    }

    @Override // le4
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        gx4[] gx4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            gx4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                gx4 gx4Var = gx4VarArr[i3];
                int max = Math.max(gx4Var.A, gx4Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    gx4 gx4Var2 = gx4VarArr[num.intValue()];
                    boolean z = gx4Var2.o;
                    if ((!z || gx4Var.o) && ((!z && gx4Var.o) || gx4Var.k < gx4Var2.k)) {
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
                if (gx4VarArr[intValue].o) {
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
            gx4 gx4Var3 = gx4VarArr[i2];
            int i7 = gx4Var3.k;
            if (gx4Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        x06 x06Var = this.p;
        if (x06Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < x06Var.size() - 1 && ((pa) x06Var.get(i)).a < b) {
            i++;
        }
        pa paVar = (pa) x06Var.get(i - 1);
        pa paVar2 = (pa) x06Var.get(i);
        long j2 = paVar.a;
        float f = (b - j2) / (paVar2.a - j2);
        return paVar.b + ((long) (f * (paVar2.b - r0)));
    }
}
