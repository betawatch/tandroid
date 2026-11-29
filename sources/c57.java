// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c57 implements v53 {
    public static final qs2 b = new qs2(new d61(new p41((byte) 14), vm7.b), new d61(new p41((byte) 15), vm7.c));
    public final ArrayList a = new ArrayList();

    @Override // v53
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((w53) arrayList.get(i)).b;
            long j4 = ((w53) arrayList.get(i)).d;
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

    @Override // v53
    public final boolean b(w53 w53Var, long j) {
        long j2 = w53Var.b;
        kze.f(j2 != -9223372036854775807L);
        kze.f(w53Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < w53Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((w53) arrayList.get(size)).b) {
                arrayList.add(size + 1, w53Var);
                return z;
            }
        }
        arrayList.add(0, w53Var);
        return z;
    }

    @Override // v53
    public final kq5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((w53) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    w53 w53Var = (w53) arrayList.get(i);
                    if (j >= w53Var.b && j < w53Var.d) {
                        arrayList2.add(w53Var);
                    }
                    if (j < w53Var.b) {
                        break;
                    }
                }
                bc9 w = kq5.w(b, arrayList2);
                hq5 p = kq5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((w53) w.get(i2)).a);
                }
                return p.f();
            }
        }
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // v53
    public final void clear() {
        this.a.clear();
    }

    @Override // v53
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((w53) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((w53) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((w53) arrayList.get(i)).b;
            long j4 = ((w53) arrayList.get(i)).d;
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

    @Override // v53
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((w53) arrayList.get(i)).b;
            if (j > j2 && j > ((w53) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
