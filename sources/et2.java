// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class et2 implements nfa {
    public final ig9 a;
    public long b;

    public et2(List list, List list2) {
        vs5 p = ys5.p();
        u4f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new dt2((nfa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // nfa
    public final boolean e() {
        int i = 0;
        while (true) {
            ig9 ig9Var = this.a;
            if (i >= ig9Var.d) {
                return false;
            }
            if (((dt2) ig9Var.get(i)).a.e()) {
                return true;
            }
            i++;
        }
    }

    @Override // nfa
    public final long g() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ig9 ig9Var = this.a;
            if (i >= ig9Var.d) {
                break;
            }
            long g = ((dt2) ig9Var.get(i)).a.g();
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

    @Override // nfa
    public final boolean r(nf6 nf6Var) {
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
                ig9 ig9Var = this.a;
                if (i >= ig9Var.d) {
                    break;
                }
                long g2 = ((dt2) ig9Var.get(i)).a.g();
                boolean z3 = g2 != Long.MIN_VALUE && g2 <= nf6Var.a;
                if (g2 == g || z3) {
                    z |= ((dt2) ig9Var.get(i)).a.r(nf6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // nfa
    public final long s() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            ig9 ig9Var = this.a;
            if (i >= ig9Var.d) {
                break;
            }
            dt2 dt2Var = (dt2) ig9Var.get(i);
            long s = dt2Var.a.s();
            ys5 ys5Var = dt2Var.b;
            if ((ys5Var.contains(1) || ys5Var.contains(2) || ys5Var.contains(4)) && s != Long.MIN_VALUE) {
                j = Math.min(j, s);
            }
            if (s != Long.MIN_VALUE) {
                j2 = Math.min(j2, s);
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

    @Override // nfa
    public final void t(long j) {
        int i = 0;
        while (true) {
            ig9 ig9Var = this.a;
            if (i >= ig9Var.d) {
                return;
            }
            ((dt2) ig9Var.get(i)).t(j);
            i++;
        }
    }
}
