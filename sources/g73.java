// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class g73 implements vqb {
    public static final m61 c = new m61(new v41(3), is7.b);
    public final lv5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g73(gk9 gk9Var) {
        long j;
        int i = gk9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            jv5 listIterator = gk9Var.listIterator(0);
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
            f73 f73Var = (f73) next;
            long j3 = f73Var.b;
            long j4 = f73Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            lv5 lv5Var = f73Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = lv5.u(lv5Var);
                this.b = new long[]{j5};
                return;
            } else {
                jv5 jv5Var = lv5.b;
                this.a = lv5.v(lv5Var, gk9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        gk9 w = lv5.w(c, gk9Var);
        int i3 = 0;
        while (i2 < w.d) {
            f73 f73Var2 = (f73) w.get(i2);
            long j6 = f73Var2.b;
            long j7 = f73Var2.c;
            lv5 lv5Var2 = f73Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((lv5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, lv5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        rtd.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, lv5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(gk9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(lv5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = lv5.q(arrayList);
    }

    @Override // vqb
    public final int a(long j) {
        int b = spc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // vqb
    public final long e(int i) {
        vaf.f(i < this.a.size());
        return this.b[i];
    }

    @Override // vqb
    public final List f(long j) {
        int f = spc.f(this.b, j, false);
        if (f != -1) {
            return (lv5) this.a.get(f);
        }
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // vqb
    public final int g() {
        return this.a.size();
    }
}
