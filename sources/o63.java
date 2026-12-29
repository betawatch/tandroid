// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o63 implements vob {
    public static final x61 c = new x61(new h51(3), qs7.b);
    public final fv5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o63(gj9 gj9Var) {
        long j;
        int i = gj9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            yr4 listIterator = gj9Var.listIterator(0);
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
            n63 n63Var = (n63) next;
            long j3 = n63Var.b;
            long j4 = n63Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            fv5 fv5Var = n63Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = fv5.u(fv5Var);
                this.b = new long[]{j5};
                return;
            } else {
                yr4 yr4Var = fv5.b;
                this.a = fv5.v(fv5Var, gj9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        gj9 x = fv5.x(c, gj9Var);
        int i3 = 0;
        while (i2 < x.d) {
            n63 n63Var2 = (n63) x.get(i2);
            long j6 = n63Var2.b;
            long j7 = n63Var2.c;
            fv5 fv5Var2 = n63Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((fv5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, fv5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        tgg.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, fv5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(gj9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(fv5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = fv5.q(arrayList);
    }

    @Override // vob
    public final long G(int i) {
        wyh.f(i < this.a.size());
        return this.b[i];
    }

    @Override // vob
    public final List V(long j) {
        int f = lbf.f(this.b, j, false);
        if (f != -1) {
            return (fv5) this.a.get(f);
        }
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // vob
    public final int g(long j) {
        int b = lbf.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // vob
    public final int o0() {
        return this.a.size();
    }
}
