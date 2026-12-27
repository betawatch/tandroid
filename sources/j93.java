// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j93 implements jyb {
    public static final a81 c = new a81(new j61(3), ry7.b);
    public final t06 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j93(tq9 tq9Var) {
        long j;
        int i = tq9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            vv4 listIterator = tq9Var.listIterator(0);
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
            i93 i93Var = (i93) next;
            long j3 = i93Var.b;
            long j4 = i93Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            t06 t06Var = i93Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = t06.u(t06Var);
                this.b = new long[]{j5};
                return;
            } else {
                vv4 vv4Var = t06.b;
                this.a = t06.v(t06Var, tq9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        tq9 x = t06.x(c, tq9Var);
        int i3 = 0;
        while (i2 < x.d) {
            i93 i93Var2 = (i93) x.get(i2);
            long j6 = i93Var2.b;
            long j7 = i93Var2.c;
            t06 t06Var2 = i93Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((t06) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, t06Var2);
                        j = j2;
                    } else {
                        j = j2;
                        rmf.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, t06Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(tq9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(t06Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = t06.q(arrayList);
    }

    @Override // jyb
    public final List C(long j) {
        int f = ghe.f(this.b, j, false);
        if (f != -1) {
            return (t06) this.a.get(f);
        }
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // jyb
    public final int Q() {
        return this.a.size();
    }

    @Override // jyb
    public final int d(long j) {
        int b = ghe.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // jyb
    public final long u(int i) {
        i4h.f(i < this.a.size());
        return this.b[i];
    }
}
