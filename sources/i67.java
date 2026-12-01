// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class i67 implements u53 {
    public static final ns2 b = new ns2(new p51(new b41((byte) 14), co7.b), new p51(new b41((byte) 15), co7.c));
    public final ArrayList a = new ArrayList();

    @Override // u53
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((v53) arrayList.get(i)).b;
            long j4 = ((v53) arrayList.get(i)).d;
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

    @Override // u53
    public final boolean b(v53 v53Var, long j) {
        long j2 = v53Var.b;
        y1f.f(j2 != -9223372036854775807L);
        y1f.f(v53Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < v53Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((v53) arrayList.get(size)).b) {
                arrayList.add(size + 1, v53Var);
                return z;
            }
        }
        arrayList.add(0, v53Var);
        return z;
    }

    @Override // u53
    public final or5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((v53) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    v53 v53Var = (v53) arrayList.get(i);
                    if (j >= v53Var.b && j < v53Var.d) {
                        arrayList2.add(v53Var);
                    }
                    if (j < v53Var.b) {
                        break;
                    }
                }
                de9 w = or5.w(b, arrayList2);
                lr5 p = or5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((v53) w.get(i2)).a);
                }
                return p.f();
            }
        }
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // u53
    public final void clear() {
        this.a.clear();
    }

    @Override // u53
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((v53) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((v53) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((v53) arrayList.get(i)).b;
            long j4 = ((v53) arrayList.get(i)).d;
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

    @Override // u53
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((v53) arrayList.get(i)).b;
            if (j > j2 && j > ((v53) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
