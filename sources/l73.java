// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l73 implements oob {
    public static final p61 c = new p61(new y41(3), gr7.b);
    public final bv5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l73(li9 li9Var) {
        long j;
        int i = li9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            zu5 listIterator = li9Var.listIterator(0);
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
            bv5 bv5Var = k73Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = bv5.u(bv5Var);
                this.b = new long[]{j5};
                return;
            } else {
                zu5 zu5Var = bv5.b;
                this.a = bv5.v(bv5Var, li9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        li9 w = bv5.w(c, li9Var);
        int i3 = 0;
        while (i2 < w.d) {
            k73 k73Var2 = (k73) w.get(i2);
            long j6 = k73Var2.b;
            long j7 = k73Var2.c;
            bv5 bv5Var2 = k73Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((bv5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, bv5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        nqd.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, bv5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(li9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(bv5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = bv5.q(arrayList);
    }

    @Override // oob
    public final int b(long j) {
        int b = smc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // oob
    public final long d(int i) {
        o7f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // oob
    public final List g(long j) {
        int f = smc.f(this.b, j, false);
        if (f != -1) {
            return (bv5) this.a.get(f);
        }
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // oob
    public final int h() {
        return this.a.size();
    }
}
