// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p63 implements rlb {
    public static final c61 c = new c61(new o41(3), dp7.b);
    public final rs5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p63(yf9 yf9Var) {
        long j;
        int i = yf9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            ps5 listIterator = yf9Var.listIterator(0);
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
            o63 o63Var = (o63) next;
            long j3 = o63Var.b;
            long j4 = o63Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            rs5 rs5Var = o63Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = rs5.u(rs5Var);
                this.b = new long[]{j5};
                return;
            } else {
                ps5 ps5Var = rs5.b;
                this.a = rs5.v(rs5Var, yf9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        yf9 w = rs5.w(c, yf9Var);
        int i3 = 0;
        while (i2 < w.d) {
            o63 o63Var2 = (o63) w.get(i2);
            long j6 = o63Var2.b;
            long j7 = o63Var2.c;
            rs5 rs5Var2 = o63Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((rs5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, rs5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        qnd.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, rs5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(yf9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(rs5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = rs5.q(arrayList);
    }

    @Override // rlb
    public final int h(long j) {
        int b = wjc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // rlb
    public final long k(int i) {
        q4f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // rlb
    public final List p(long j) {
        int f = wjc.f(this.b, j, false);
        if (f != -1) {
            return (rs5) this.a.get(f);
        }
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // rlb
    public final int y() {
        return this.a.size();
    }
}
