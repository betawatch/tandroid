// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gg7 implements h93 {
    public static final bw2 b = new bw2(new a81(new j61((byte) 14), ry7.b), new a81(new j61((byte) 15), ry7.c));
    public final ArrayList a = new ArrayList();

    @Override // h93
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((i93) arrayList.get(i)).b;
            long j4 = ((i93) arrayList.get(i)).d;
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

    @Override // h93
    public final boolean b(i93 i93Var, long j) {
        long j2 = i93Var.b;
        i4h.f(j2 != -9223372036854775807L);
        i4h.f(i93Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < i93Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((i93) arrayList.get(size)).b) {
                arrayList.add(size + 1, i93Var);
                return z;
            }
        }
        arrayList.add(0, i93Var);
        return z;
    }

    @Override // h93
    public final t06 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((i93) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    i93 i93Var = (i93) arrayList.get(i);
                    if (j >= i93Var.b && j < i93Var.d) {
                        arrayList2.add(i93Var);
                    }
                    if (j < i93Var.b) {
                        break;
                    }
                }
                tq9 x = t06.x(b, arrayList2);
                r06 p = t06.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((i93) x.get(i2)).a);
                }
                return p.g();
            }
        }
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // h93
    public final void clear() {
        this.a.clear();
    }

    @Override // h93
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((i93) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((i93) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((i93) arrayList.get(i)).b;
            long j4 = ((i93) arrayList.get(i)).d;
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

    @Override // h93
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((i93) arrayList.get(i)).b;
            if (j > j2 && j > ((i93) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
