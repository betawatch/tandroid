// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q93 implements kxb {
    public static final e81 c = new e81(new n61(3), gy7.b);
    public final x06 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q93(zp9 zp9Var) {
        long j;
        int i = zp9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            zv4 listIterator = zp9Var.listIterator(0);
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
            p93 p93Var = (p93) next;
            long j3 = p93Var.b;
            long j4 = p93Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            x06 x06Var = p93Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = x06.u(x06Var);
                this.b = new long[]{j5};
                return;
            } else {
                zv4 zv4Var = x06.b;
                this.a = x06.v(x06Var, zp9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        zp9 x = x06.x(c, zp9Var);
        int i3 = 0;
        while (i2 < x.d) {
            p93 p93Var2 = (p93) x.get(i2);
            long j6 = p93Var2.b;
            long j7 = p93Var2.c;
            x06 x06Var2 = p93Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((x06) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, x06Var2);
                        j = j2;
                    } else {
                        j = j2;
                        b2e.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, x06Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(zp9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(x06Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = x06.q(arrayList);
    }

    @Override // kxb
    public final int d(long j) {
        int b = swc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // kxb
    public final long j(int i) {
        tjf.f(i < this.a.size());
        return this.b[i];
    }

    @Override // kxb
    public final List p(long j) {
        int f = swc.f(this.b, j, false);
        if (f != -1) {
            return (x06) this.a.get(f);
        }
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // kxb
    public final int q() {
        return this.a.size();
    }
}
