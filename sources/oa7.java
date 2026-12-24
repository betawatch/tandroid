// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class oa7 implements e73 {
    public static final yt2 b = new yt2(new m61(new v41((byte) 14), is7.b), new m61(new v41((byte) 15), is7.c));
    public final ArrayList a = new ArrayList();

    @Override // e73
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((f73) arrayList.get(i)).b;
            long j4 = ((f73) arrayList.get(i)).d;
            if (j < j3) {
                j2 = j2 == -9223372036854775807L ? j3 : Math.min(j2, j3);
            } else {
                if (j < j4) {
                    j2 = j2 == -9223372036854775807L ? j4 : Math.min(j2, j4);
                }
                i++;
            }
        }
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        return Long.MIN_VALUE;
    }

    @Override // e73
    public final boolean b(f73 f73Var, long j) {
        long j2 = f73Var.b;
        vaf.f(j2 != -9223372036854775807L);
        vaf.f(f73Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < f73Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((f73) arrayList.get(size)).b) {
                arrayList.add(size + 1, f73Var);
                return z;
            }
        }
        arrayList.add(0, f73Var);
        return z;
    }

    @Override // e73
    public final lv5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((f73) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    f73 f73Var = (f73) arrayList.get(i);
                    if (j >= f73Var.b && j < f73Var.d) {
                        arrayList2.add(f73Var);
                    }
                    if (j < f73Var.b) {
                        break;
                    }
                }
                gk9 w = lv5.w(b, arrayList2);
                iv5 p = lv5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((f73) w.get(i2)).a);
                }
                return p.f();
            }
        }
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // e73
    public final void clear() {
        this.a.clear();
    }

    @Override // e73
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((f73) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((f73) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((f73) arrayList.get(i)).b;
            long j4 = ((f73) arrayList.get(i)).d;
            if (j4 > j) {
                if (j3 > j) {
                    break;
                }
                j2 = Math.max(j2, j3);
            } else {
                j2 = Math.max(j2, j4);
            }
        }
        return j2;
    }

    @Override // e73
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((f73) arrayList.get(i)).b;
            if (j > j2 && j > ((f73) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
