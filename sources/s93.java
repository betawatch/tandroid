// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s93 implements pyb {
    public static final g81 c = new g81(new p61(3), uy7.b);
    public final b16 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s93(zq9 zq9Var) {
        long j;
        int i = zq9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            bw4 listIterator = zq9Var.listIterator(0);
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
            r93 r93Var = (r93) next;
            long j3 = r93Var.b;
            long j4 = r93Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            b16 b16Var = r93Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = b16.u(b16Var);
                this.b = new long[]{j5};
                return;
            } else {
                bw4 bw4Var = b16.b;
                this.a = b16.v(b16Var, zq9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        zq9 x = b16.x(c, zq9Var);
        int i3 = 0;
        while (i2 < x.d) {
            r93 r93Var2 = (r93) x.get(i2);
            long j6 = r93Var2.b;
            long j7 = r93Var2.c;
            b16 b16Var2 = r93Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((b16) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, b16Var2);
                        j = j2;
                    } else {
                        j = j2;
                        j3e.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, b16Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(zq9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(b16Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = b16.q(arrayList);
    }

    @Override // pyb
    public final int d(long j) {
        int b = ayc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // pyb
    public final long j(int i) {
        alf.f(i < this.a.size());
        return this.b[i];
    }

    @Override // pyb
    public final List p(long j) {
        int f = ayc.f(this.b, j, false);
        if (f != -1) {
            return (b16) this.a.get(f);
        }
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // pyb
    public final int q() {
        return this.a.size();
    }
}
