// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jt2 implements iga {
    public final mh9 a;
    public long b;

    public jt2(List list, List list2) {
        zt5 p = cu5.p();
        p5f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new it2((iga) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // iga
    public final boolean e() {
        int i = 0;
        while (true) {
            mh9 mh9Var = this.a;
            if (i >= mh9Var.d) {
                return false;
            }
            if (((it2) mh9Var.get(i)).a.e()) {
                return true;
            }
            i++;
        }
    }

    @Override // iga
    public final long g() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            mh9 mh9Var = this.a;
            if (i >= mh9Var.d) {
                break;
            }
            long g = ((it2) mh9Var.get(i)).a.g();
            if (g != Long.MIN_VALUE) {
                j = Math.min(j, g);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // iga
    public final boolean s(sg6 sg6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long g = g();
            if (g == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                mh9 mh9Var = this.a;
                if (i >= mh9Var.d) {
                    break;
                }
                long g2 = ((it2) mh9Var.get(i)).a.g();
                boolean z3 = g2 != Long.MIN_VALUE && g2 <= sg6Var.a;
                if (g2 == g || z3) {
                    z |= ((it2) mh9Var.get(i)).a.s(sg6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // iga
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            mh9 mh9Var = this.a;
            if (i >= mh9Var.d) {
                break;
            }
            it2 it2Var = (it2) mh9Var.get(i);
            long t = it2Var.a.t();
            cu5 cu5Var = it2Var.b;
            if ((cu5Var.contains(1) || cu5Var.contains(2) || cu5Var.contains(4)) && t != Long.MIN_VALUE) {
                j = Math.min(j, t);
            }
            if (t != Long.MIN_VALUE) {
                j2 = Math.min(j2, t);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.b = j;
            return j;
        }
        if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j3 = this.b;
        return j3 != -9223372036854775807L ? j3 : j2;
    }

    @Override // iga
    public final void u(long j) {
        int i = 0;
        while (true) {
            mh9 mh9Var = this.a;
            if (i >= mh9Var.d) {
                return;
            }
            ((it2) mh9Var.get(i)).u(j);
            i++;
        }
    }
}
