// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class d77 implements o63 {
    public static final gt2 b = new gt2(new c61(new o41((byte) 14), so7.b), new c61(new o41((byte) 15), so7.c));
    public final ArrayList a = new ArrayList();

    @Override // o63
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((p63) arrayList.get(i)).b;
            long j4 = ((p63) arrayList.get(i)).d;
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

    @Override // o63
    public final boolean b(p63 p63Var, long j) {
        long j2 = p63Var.b;
        v2f.f(j2 != -9223372036854775807L);
        v2f.f(p63Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < p63Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((p63) arrayList.get(size)).b) {
                arrayList.add(size + 1, p63Var);
                return z;
            }
        }
        arrayList.add(0, p63Var);
        return z;
    }

    @Override // o63
    public final ks5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((p63) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    p63 p63Var = (p63) arrayList.get(i);
                    if (j >= p63Var.b && j < p63Var.d) {
                        arrayList2.add(p63Var);
                    }
                    if (j < p63Var.b) {
                        break;
                    }
                }
                te9 w = ks5.w(b, arrayList2);
                hs5 p = ks5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((p63) w.get(i2)).a);
                }
                return p.f();
            }
        }
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // o63
    public final void clear() {
        this.a.clear();
    }

    @Override // o63
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((p63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((p63) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((p63) arrayList.get(i)).b;
            long j4 = ((p63) arrayList.get(i)).d;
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

    @Override // o63
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((p63) arrayList.get(i)).b;
            if (j > j2 && j > ((p63) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
