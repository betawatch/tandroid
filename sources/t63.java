// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class t63 implements zlb {
    public static final h61 c = new h61(new t41(3), jp7.b);
    public final ys5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t63(ig9 ig9Var) {
        long j;
        int i = ig9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            ws5 listIterator = ig9Var.listIterator(0);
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
            s63 s63Var = (s63) next;
            long j3 = s63Var.b;
            long j4 = s63Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            ys5 ys5Var = s63Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = ys5.u(ys5Var);
                this.b = new long[]{j5};
                return;
            } else {
                ws5 ws5Var = ys5.b;
                this.a = ys5.v(ys5Var, ig9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        ig9 w = ys5.w(c, ig9Var);
        int i3 = 0;
        while (i2 < w.d) {
            s63 s63Var2 = (s63) w.get(i2);
            long j6 = s63Var2.b;
            long j7 = s63Var2.c;
            ys5 ys5Var2 = s63Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((ys5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, ys5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        vnd.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, ys5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(ig9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(ys5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = ys5.q(arrayList);
    }

    @Override // zlb
    public final int a(long j) {
        int b = dkc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // zlb
    public final long d(int i) {
        u4f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // zlb
    public final List f(long j) {
        int f = dkc.f(this.b, j, false);
        if (f != -1) {
            return (ys5) this.a.get(f);
        }
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // zlb
    public final int g() {
        return this.a.size();
    }
}
