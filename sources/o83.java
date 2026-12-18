// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o83 implements owb {
    public static final g71 c = new g71(new p51(3), jx7.b);
    public final uz5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o83(hp9 hp9Var) {
        long j;
        int i = hp9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            xu4 listIterator = hp9Var.listIterator(0);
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
            n83 n83Var = (n83) next;
            long j3 = n83Var.b;
            long j4 = n83Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            uz5 uz5Var = n83Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = uz5.u(uz5Var);
                this.b = new long[]{j5};
                return;
            } else {
                xu4 xu4Var = uz5.b;
                this.a = uz5.v(uz5Var, hp9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        hp9 x = uz5.x(c, hp9Var);
        int i3 = 0;
        while (i2 < x.d) {
            n83 n83Var2 = (n83) x.get(i2);
            long j6 = n83Var2.b;
            long j7 = n83Var2.c;
            uz5 uz5Var2 = n83Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((uz5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, uz5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        v0e.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, uz5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(hp9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(uz5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = uz5.q(arrayList);
    }

    @Override // owb
    public final int a(long j) {
        int b = ovc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // owb
    public final long d(int i) {
        nif.f(i < this.a.size());
        return this.b[i];
    }

    @Override // owb
    public final List h(long j) {
        int f = ovc.f(this.b, j, false);
        if (f != -1) {
            return (uz5) this.a.get(f);
        }
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // owb
    public final int l() {
        return this.a.size();
    }
}
