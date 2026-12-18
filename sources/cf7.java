// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cf7 implements m83 {
    public static final gv2 b = new gv2(new g71(new p51((byte) 14), jx7.b), new g71(new p51((byte) 15), jx7.c));
    public final ArrayList a = new ArrayList();

    @Override // m83
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((n83) arrayList.get(i)).b;
            long j4 = ((n83) arrayList.get(i)).d;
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

    @Override // m83
    public final boolean b(n83 n83Var, long j) {
        long j2 = n83Var.b;
        nif.f(j2 != -9223372036854775807L);
        nif.f(n83Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < n83Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((n83) arrayList.get(size)).b) {
                arrayList.add(size + 1, n83Var);
                return z;
            }
        }
        arrayList.add(0, n83Var);
        return z;
    }

    @Override // m83
    public final uz5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((n83) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    n83 n83Var = (n83) arrayList.get(i);
                    if (j >= n83Var.b && j < n83Var.d) {
                        arrayList2.add(n83Var);
                    }
                    if (j < n83Var.b) {
                        break;
                    }
                }
                hp9 x = uz5.x(b, arrayList2);
                sz5 p = uz5.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((n83) x.get(i2)).a);
                }
                return p.g();
            }
        }
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // m83
    public final void clear() {
        this.a.clear();
    }

    @Override // m83
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((n83) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((n83) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((n83) arrayList.get(i)).b;
            long j4 = ((n83) arrayList.get(i)).d;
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

    @Override // m83
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((n83) arrayList.get(i)).b;
            if (j > j2 && j > ((n83) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
