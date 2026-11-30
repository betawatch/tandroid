// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class k57 implements z43 {
    public static final ur2 b = new ur2(new e51(new q31((byte) 14), cn7.b), new e51(new q31((byte) 15), cn7.c));
    public final ArrayList a = new ArrayList();

    @Override // z43
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((a53) arrayList.get(i)).b;
            long j4 = ((a53) arrayList.get(i)).d;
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

    @Override // z43
    public final boolean b(a53 a53Var, long j) {
        long j2 = a53Var.b;
        u0f.f(j2 != -9223372036854775807L);
        u0f.f(a53Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < a53Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((a53) arrayList.get(size)).b) {
                arrayList.add(size + 1, a53Var);
                return z;
            }
        }
        arrayList.add(0, a53Var);
        return z;
    }

    @Override // z43
    public final sq5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((a53) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    a53 a53Var = (a53) arrayList.get(i);
                    if (j >= a53Var.b && j < a53Var.d) {
                        arrayList2.add(a53Var);
                    }
                    if (j < a53Var.b) {
                        break;
                    }
                }
                yc9 w = sq5.w(b, arrayList2);
                pq5 p = sq5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((a53) w.get(i2)).a);
                }
                return p.f();
            }
        }
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // z43
    public final void clear() {
        this.a.clear();
    }

    @Override // z43
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((a53) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((a53) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((a53) arrayList.get(i)).b;
            long j4 = ((a53) arrayList.get(i)).d;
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

    @Override // z43
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((a53) arrayList.get(i)).b;
            if (j > j2 && j > ((a53) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
