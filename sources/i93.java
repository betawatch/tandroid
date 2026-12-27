// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i93 implements dxb {
    public static final z71 c = new z71(new i61(3), dy7.b);
    public final r06 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i93(up9 up9Var) {
        long j;
        int i = up9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            uv4 listIterator = up9Var.listIterator(0);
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
            h93 h93Var = (h93) next;
            long j3 = h93Var.b;
            long j4 = h93Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            r06 r06Var = h93Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = r06.u(r06Var);
                this.b = new long[]{j5};
                return;
            } else {
                uv4 uv4Var = r06.b;
                this.a = r06.v(r06Var, up9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        up9 x = r06.x(c, up9Var);
        int i3 = 0;
        while (i2 < x.d) {
            h93 h93Var2 = (h93) x.get(i2);
            long j6 = h93Var2.b;
            long j7 = h93Var2.c;
            r06 r06Var2 = h93Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((r06) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, r06Var2);
                        j = j2;
                    } else {
                        j = j2;
                        flf.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, r06Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(up9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(r06Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = r06.q(arrayList);
    }

    @Override // dxb
    public final List C(long j) {
        int f = ufe.f(this.b, j, false);
        if (f != -1) {
            return (r06) this.a.get(f);
        }
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // dxb
    public final int Q() {
        return this.a.size();
    }

    @Override // dxb
    public final int d(long j) {
        int b = ufe.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // dxb
    public final long u(int i) {
        v2h.f(i < this.a.size());
        return this.b[i];
    }
}
