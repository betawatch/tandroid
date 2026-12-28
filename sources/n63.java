// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n63 implements nmb {
    public static final w61 c = new w61(new g51(3), lr7.b);
    public final dv5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n63(oh9 oh9Var) {
        long j;
        int i = oh9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            xr4 listIterator = oh9Var.listIterator(0);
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
            m63 m63Var = (m63) next;
            long j3 = m63Var.b;
            long j4 = m63Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            dv5 dv5Var = m63Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = dv5.u(dv5Var);
                this.b = new long[]{j5};
                return;
            } else {
                xr4 xr4Var = dv5.b;
                this.a = dv5.v(dv5Var, oh9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        oh9 x = dv5.x(c, oh9Var);
        int i3 = 0;
        while (i2 < x.d) {
            m63 m63Var2 = (m63) x.get(i2);
            long j6 = m63Var2.b;
            long j7 = m63Var2.c;
            dv5 dv5Var2 = m63Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((dv5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, dv5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        cdg.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, dv5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(oh9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(dv5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = dv5.q(arrayList);
    }

    @Override // nmb
    public final long G(int i) {
        evh.f(i < this.a.size());
        return this.b[i];
    }

    @Override // nmb
    public final List S(long j) {
        int f = t7f.f(this.b, j, false);
        if (f != -1) {
            return (dv5) this.a.get(f);
        }
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // nmb
    public final int g(long j) {
        int b = t7f.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // nmb
    public final int n0() {
        return this.a.size();
    }
}
