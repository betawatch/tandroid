// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i97 implements l63 {
    public static final mt2 b = new mt2(new w61(new g51((byte) 14), lr7.b), new w61(new g51((byte) 15), lr7.c));
    public final ArrayList a = new ArrayList();

    @Override // l63
    public final dv5 C(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((m63) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    m63 m63Var = (m63) arrayList.get(i);
                    if (j >= m63Var.b && j < m63Var.d) {
                        arrayList2.add(m63Var);
                    }
                    if (j < m63Var.b) {
                        break;
                    }
                }
                oh9 x = dv5.x(b, arrayList2);
                bv5 p = dv5.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((m63) x.get(i2)).a);
                }
                return p.g();
            }
        }
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // l63
    public final long W(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((m63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((m63) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((m63) arrayList.get(i)).b;
            long j4 = ((m63) arrayList.get(i)).d;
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

    @Override // l63
    public final void clear() {
        this.a.clear();
    }

    @Override // l63
    public final long f(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((m63) arrayList.get(i)).b;
            long j4 = ((m63) arrayList.get(i)).d;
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

    @Override // l63
    public final boolean j(m63 m63Var, long j) {
        long j2 = m63Var.b;
        evh.f(j2 != -9223372036854775807L);
        evh.f(m63Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < m63Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((m63) arrayList.get(size)).b) {
                arrayList.add(size + 1, m63Var);
                return z;
            }
        }
        arrayList.add(0, m63Var);
        return z;
    }

    @Override // l63
    public final void n0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((m63) arrayList.get(i)).b;
            if (j > j2 && j > ((m63) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
