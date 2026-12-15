// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m97 implements j73 {
    public static final au2 b = new au2(new p61(new y41((byte) 14), gr7.b), new p61(new y41((byte) 15), gr7.c));
    public final ArrayList a = new ArrayList();

    @Override // j73
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((k73) arrayList.get(i)).b;
            long j4 = ((k73) arrayList.get(i)).d;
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

    @Override // j73
    public final boolean b(k73 k73Var, long j) {
        long j2 = k73Var.b;
        o7f.f(j2 != -9223372036854775807L);
        o7f.f(k73Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < k73Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((k73) arrayList.get(size)).b) {
                arrayList.add(size + 1, k73Var);
                return z;
            }
        }
        arrayList.add(0, k73Var);
        return z;
    }

    @Override // j73
    public final bv5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((k73) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    k73 k73Var = (k73) arrayList.get(i);
                    if (j >= k73Var.b && j < k73Var.d) {
                        arrayList2.add(k73Var);
                    }
                    if (j < k73Var.b) {
                        break;
                    }
                }
                li9 w = bv5.w(b, arrayList2);
                yu5 p = bv5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((k73) w.get(i2)).a);
                }
                return p.f();
            }
        }
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // j73
    public final void clear() {
        this.a.clear();
    }

    @Override // j73
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((k73) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((k73) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((k73) arrayList.get(i)).b;
            long j4 = ((k73) arrayList.get(i)).d;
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

    @Override // j73
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((k73) arrayList.get(i)).b;
            if (j > j2 && j > ((k73) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
