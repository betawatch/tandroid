// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class l87 implements v63 {
    public static final ot2 b = new ot2(new m61(new y41((byte) 14), eq7.b), new m61(new y41((byte) 15), eq7.c));
    public final ArrayList a = new ArrayList();

    @Override // v63
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((w63) arrayList.get(i)).b;
            long j4 = ((w63) arrayList.get(i)).d;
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

    @Override // v63
    public final boolean b(w63 w63Var, long j) {
        long j2 = w63Var.b;
        g5f.f(j2 != -9223372036854775807L);
        g5f.f(w63Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < w63Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((w63) arrayList.get(size)).b) {
                arrayList.add(size + 1, w63Var);
                return z;
            }
        }
        arrayList.add(0, w63Var);
        return z;
    }

    @Override // v63
    public final bu5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((w63) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    w63 w63Var = (w63) arrayList.get(i);
                    if (j >= w63Var.b && j < w63Var.d) {
                        arrayList2.add(w63Var);
                    }
                    if (j < w63Var.b) {
                        break;
                    }
                }
                dh9 w = bu5.w(b, arrayList2);
                yt5 p = bu5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((w63) w.get(i2)).a);
                }
                return p.f();
            }
        }
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // v63
    public final void clear() {
        this.a.clear();
    }

    @Override // v63
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((w63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((w63) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((w63) arrayList.get(i)).b;
            long j4 = ((w63) arrayList.get(i)).d;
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

    @Override // v63
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((w63) arrayList.get(i)).b;
            if (j > j2 && j > ((w63) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
