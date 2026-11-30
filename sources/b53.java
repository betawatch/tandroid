// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class b53 implements fib {
    public static final e51 c = new e51(new q31(3), cn7.b);
    public final sq5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b53(yc9 yc9Var) {
        long j;
        int i = yc9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            qq5 listIterator = yc9Var.listIterator(0);
            Object next = listIterator.next();
            if (listIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i2 < 4 && listIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(listIterator.next());
                    i2++;
                }
                if (listIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            a53 a53Var = (a53) next;
            long j3 = a53Var.b;
            long j4 = a53Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            sq5 sq5Var = a53Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = sq5.u(sq5Var);
                this.b = new long[]{j5};
                return;
            } else {
                qq5 qq5Var = sq5.b;
                this.a = sq5.v(sq5Var, yc9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        yc9 w = sq5.w(c, yc9Var);
        int i3 = 0;
        while (i2 < w.d) {
            a53 a53Var2 = (a53) w.get(i2);
            long j6 = a53Var2.b;
            long j7 = a53Var2.c;
            sq5 sq5Var2 = a53Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((sq5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, sq5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        xjd.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, sq5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(yc9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(sq5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = sq5.q(arrayList);
    }

    @Override // fib
    public final int b(long j) {
        int b = egc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // fib
    public final long i(int i) {
        u0f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // fib
    public final List m(long j) {
        int f = egc.f(this.b, j, false);
        if (f != -1) {
            return (sq5) this.a.get(f);
        }
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // fib
    public final int q() {
        return this.a.size();
    }
}
