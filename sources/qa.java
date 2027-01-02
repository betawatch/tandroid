// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qa extends oi0 {
    public final aa3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final xp5 p;
    public final peb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public eo6 v;

    public qa(l8f l8fVar, int[] iArr, aa3 aa3Var, xp5 xp5Var) {
        super(0, l8fVar, iArr);
        this.h = aa3Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = xp5.q(xp5Var);
        this.q = peb.a;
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
            vp5 vp5Var = (vp5) arrayList.get(i);
            if (vp5Var != null) {
                vp5Var.c(new pa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            eo6 eo6Var = (eo6) p1i.c(list);
            long j = eo6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = eo6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // z64
    public final void b(long j, long j2, long j3, List list, fo6[] fo6VarArr) {
        long y;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= fo6VarArr.length || !fo6VarArr[i].next()) {
            int length = fo6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    y = y(list);
                    break;
                }
                fo6 fo6Var = fo6VarArr[i2];
                if (fo6Var.next()) {
                    y = fo6Var.F() - fo6Var.i();
                    break;
                }
                i2++;
            }
        } else {
            fo6 fo6Var2 = fo6VarArr[this.s];
            y = fo6Var2.F() - fo6Var2.i();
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
        int e = list.isEmpty() ? -1 : e(((eo6) p1i.c(list)).d);
        if (e != -1) {
            i3 = ((eo6) p1i.c(list)).e;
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

    @Override // z64
    public final int d() {
        return this.s;
    }

    @Override // oi0, z64
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // oi0, z64
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((eo6) p1i.c(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (eo6) p1i.c(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long J = ojf.J(((eo6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (J >= j3) {
            wo4 wo4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                eo6 eo6Var = (eo6) list.get(i3);
                wo4 wo4Var2 = eo6Var.d;
                if (ojf.J(eo6Var.h - j, this.r) >= j3 && wo4Var2.k < wo4Var.k && (i = wo4Var2.B) != -1 && i <= this.m && (i2 = wo4Var2.A) != -1 && i2 <= this.l && i < wo4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // oi0, z64
    public final void l() {
        this.v = null;
    }

    @Override // z64
    public final int o() {
        return this.t;
    }

    @Override // oi0, z64
    public final void q(float f) {
        this.r = f;
    }

    @Override // z64
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        wo4[] wo4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            wo4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                wo4 wo4Var = wo4VarArr[i3];
                int max = Math.max(wo4Var.A, wo4Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    wo4 wo4Var2 = wo4VarArr[num.intValue()];
                    boolean z = wo4Var2.o;
                    if ((!z || wo4Var.o) && ((!z && wo4Var.o) || wo4Var.k < wo4Var2.k)) {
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
                if (wo4VarArr[intValue].o) {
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
            wo4 wo4Var3 = wo4VarArr[i2];
            int i7 = wo4Var3.k;
            if (wo4Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        xp5 xp5Var = this.p;
        if (xp5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < xp5Var.size() - 1 && ((pa) xp5Var.get(i)).a < b) {
            i++;
        }
        pa paVar = (pa) xp5Var.get(i - 1);
        pa paVar2 = (pa) xp5Var.get(i);
        long j2 = paVar.a;
        float f = (b - j2) / (paVar2.a - j2);
        return paVar.b + ((long) (f * (paVar2.b - r0)));
    }
}
