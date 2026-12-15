// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class l73 implements job {
    public static final p61 c = new p61(new y41(3), dr7.b);
    public final yu5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l73(ii9 ii9Var) {
        long j;
        int i = ii9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            wu5 listIterator = ii9Var.listIterator(0);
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
            k73 k73Var = (k73) next;
            long j3 = k73Var.b;
            long j4 = k73Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            yu5 yu5Var = k73Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = yu5.u(yu5Var);
                this.b = new long[]{j5};
                return;
            } else {
                wu5 wu5Var = yu5.b;
                this.a = yu5.v(yu5Var, ii9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        ii9 w = yu5.w(c, ii9Var);
        int i3 = 0;
        while (i2 < w.d) {
            k73 k73Var2 = (k73) w.get(i2);
            long j6 = k73Var2.b;
            long j7 = k73Var2.c;
            yu5 yu5Var2 = k73Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((yu5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, yu5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        jqd.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, yu5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(ii9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(yu5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = yu5.q(arrayList);
    }

    @Override // job
    public final int b(long j) {
        int b = nmc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // job
    public final long d(int i) {
        k7f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // job
    public final List g(long j) {
        int f = nmc.f(this.b, j, false);
        if (f != -1) {
            return (yu5) this.a.get(f);
        }
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // job
    public final int h() {
        return this.a.size();
    }
}
