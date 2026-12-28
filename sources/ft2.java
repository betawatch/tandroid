// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ft2 implements oga {
    public final oh9 a;
    public long b;

    public ft2(List list, List list2) {
        bv5 p = dv5.p();
        evh.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new et2((oga) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override // oga
    public final boolean f() {
        int i = 0;
        while (true) {
            oh9 oh9Var = this.a;
            if (i >= oh9Var.d) {
                return false;
            }
            if (((et2) oh9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // oga
    public final long j() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            oh9 oh9Var = this.a;
            if (i >= oh9Var.d) {
                break;
            }
            long j2 = ((et2) oh9Var.get(i)).a.j();
            if (j2 != Long.MIN_VALUE) {
                j = Math.min(j, j2);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // oga
    public final boolean t(sh6 sh6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long j = j();
            if (j == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                oh9 oh9Var = this.a;
                if (i >= oh9Var.d) {
                    break;
                }
                long j2 = ((et2) oh9Var.get(i)).a.j();
                boolean z3 = j2 != Long.MIN_VALUE && j2 <= sh6Var.a;
                if (j2 == j || z3) {
                    z |= ((et2) oh9Var.get(i)).a.t(sh6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // oga
    public final long u() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            oh9 oh9Var = this.a;
            if (i >= oh9Var.d) {
                break;
            }
            et2 et2Var = (et2) oh9Var.get(i);
            long u = et2Var.a.u();
            dv5 dv5Var = et2Var.b;
            if ((dv5Var.contains(1) || dv5Var.contains(2) || dv5Var.contains(4)) && u != Long.MIN_VALUE) {
                j = Math.min(j, u);
            }
            if (u != Long.MIN_VALUE) {
                j2 = Math.min(j2, u);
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

    @Override // oga
    public final void v(long j) {
        int i = 0;
        while (true) {
            oh9 oh9Var = this.a;
            if (i >= oh9Var.d) {
                return;
            }
            ((et2) oh9Var.get(i)).v(j);
            i++;
        }
    }
}
