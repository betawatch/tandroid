// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ag7 implements o93 {
    public static final hw2 b = new hw2(new e81(new n61((byte) 14), gy7.b), new e81(new n61((byte) 15), gy7.c));
    public final ArrayList a = new ArrayList();

    @Override // o93
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((p93) arrayList.get(i)).b;
            long j4 = ((p93) arrayList.get(i)).d;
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

    @Override // o93
    public final boolean b(p93 p93Var, long j) {
        long j2 = p93Var.b;
        tjf.f(j2 != -9223372036854775807L);
        tjf.f(p93Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < p93Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((p93) arrayList.get(size)).b) {
                arrayList.add(size + 1, p93Var);
                return z;
            }
        }
        arrayList.add(0, p93Var);
        return z;
    }

    @Override // o93
    public final x06 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((p93) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    p93 p93Var = (p93) arrayList.get(i);
                    if (j >= p93Var.b && j < p93Var.d) {
                        arrayList2.add(p93Var);
                    }
                    if (j < p93Var.b) {
                        break;
                    }
                }
                zp9 x = x06.x(b, arrayList2);
                v06 p = x06.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((p93) x.get(i2)).a);
                }
                return p.g();
            }
        }
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // o93
    public final void clear() {
        this.a.clear();
    }

    @Override // o93
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((p93) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((p93) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((p93) arrayList.get(i)).b;
            long j4 = ((p93) arrayList.get(i)).d;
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

    @Override // o93
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((p93) arrayList.get(i)).b;
            if (j > j2 && j > ((p93) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
