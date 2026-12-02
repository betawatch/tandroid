// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class c77 implements n63 {
    public static final ft2 b = new ft2(new b61(new n41((byte) 14), so7.b), new b61(new n41((byte) 15), so7.c));
    public final ArrayList a = new ArrayList();

    @Override // n63
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((o63) arrayList.get(i)).b;
            long j4 = ((o63) arrayList.get(i)).d;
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

    @Override // n63
    public final boolean b(o63 o63Var, long j) {
        long j2 = o63Var.b;
        w2f.f(j2 != -9223372036854775807L);
        w2f.f(o63Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < o63Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((o63) arrayList.get(size)).b) {
                arrayList.add(size + 1, o63Var);
                return z;
            }
        }
        arrayList.add(0, o63Var);
        return z;
    }

    @Override // n63
    public final js5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((o63) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    o63 o63Var = (o63) arrayList.get(i);
                    if (j >= o63Var.b && j < o63Var.d) {
                        arrayList2.add(o63Var);
                    }
                    if (j < o63Var.b) {
                        break;
                    }
                }
                te9 w = js5.w(b, arrayList2);
                gs5 p = js5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((o63) w.get(i2)).a);
                }
                return p.f();
            }
        }
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // n63
    public final void clear() {
        this.a.clear();
    }

    @Override // n63
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((o63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((o63) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((o63) arrayList.get(i)).b;
            long j4 = ((o63) arrayList.get(i)).d;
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

    @Override // n63
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((o63) arrayList.get(i)).b;
            if (j > j2 && j > ((o63) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
