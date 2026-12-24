// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pg7 implements q93 {
    public static final jw2 b = new jw2(new g81(new p61((byte) 14), uy7.b), new g81(new p61((byte) 15), uy7.c));
    public final ArrayList a = new ArrayList();

    @Override // q93
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((r93) arrayList.get(i)).b;
            long j4 = ((r93) arrayList.get(i)).d;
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

    @Override // q93
    public final boolean b(r93 r93Var, long j) {
        long j2 = r93Var.b;
        alf.f(j2 != -9223372036854775807L);
        alf.f(r93Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < r93Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((r93) arrayList.get(size)).b) {
                arrayList.add(size + 1, r93Var);
                return z;
            }
        }
        arrayList.add(0, r93Var);
        return z;
    }

    @Override // q93
    public final b16 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((r93) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    r93 r93Var = (r93) arrayList.get(i);
                    if (j >= r93Var.b && j < r93Var.d) {
                        arrayList2.add(r93Var);
                    }
                    if (j < r93Var.b) {
                        break;
                    }
                }
                zq9 x = b16.x(b, arrayList2);
                z06 p = b16.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((r93) x.get(i2)).a);
                }
                return p.g();
            }
        }
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // q93
    public final void clear() {
        this.a.clear();
    }

    @Override // q93
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((r93) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((r93) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((r93) arrayList.get(i)).b;
            long j4 = ((r93) arrayList.get(i)).d;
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

    @Override // q93
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((r93) arrayList.get(i)).b;
            if (j > j2 && j > ((r93) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
