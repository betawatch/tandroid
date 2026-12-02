// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class p63 implements ekb {
    public static final b61 c = new b61(new n41(3), so7.b);
    public final js5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p63(te9 te9Var) {
        long j;
        int i = te9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            hs5 listIterator = te9Var.listIterator(0);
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
            js5 js5Var = o63Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = js5.u(js5Var);
                this.b = new long[]{j5};
                return;
            } else {
                hs5 hs5Var = js5.b;
                this.a = js5.v(js5Var, te9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        te9 w = js5.w(c, te9Var);
        int i3 = 0;
        while (i2 < w.d) {
            o63 o63Var2 = (o63) w.get(i2);
            long j6 = o63Var2.b;
            long j7 = o63Var2.c;
            js5 js5Var2 = o63Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((js5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, js5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        bmd.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, js5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(te9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(js5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = js5.q(arrayList);
    }

    @Override // ekb
    public final int a(long j) {
        int b = hic.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // ekb
    public final long d(int i) {
        w2f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // ekb
    public final List f(long j) {
        int f = hic.f(this.b, j, false);
        if (f != -1) {
            return (js5) this.a.get(f);
        }
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // ekb
    public final int g() {
        return this.a.size();
    }
}
