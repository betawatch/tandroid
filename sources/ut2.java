// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ut2 implements iha {
    public final ii9 a;
    public long b;

    public ut2(List list, List list2) {
        vu5 p = yu5.p();
        k7f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new tt2((iha) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // iha
    public final boolean d() {
        int i = 0;
        while (true) {
            ii9 ii9Var = this.a;
            if (i >= ii9Var.d) {
                return false;
            }
            if (((tt2) ii9Var.get(i)).a.d()) {
                return true;
            }
            i++;
        }
    }

    @Override // iha
    public final long g() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ii9 ii9Var = this.a;
            if (i >= ii9Var.d) {
                break;
            }
            long g = ((tt2) ii9Var.get(i)).a.g();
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

    @Override // iha
    public final boolean u(ph6 ph6Var) {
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
                ii9 ii9Var = this.a;
                if (i >= ii9Var.d) {
                    break;
                }
                long g2 = ((tt2) ii9Var.get(i)).a.g();
                boolean z3 = g2 != Long.MIN_VALUE && g2 <= ph6Var.a;
                if (g2 == g || z3) {
                    z |= ((tt2) ii9Var.get(i)).a.u(ph6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // iha
    public final long v() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            ii9 ii9Var = this.a;
            if (i >= ii9Var.d) {
                break;
            }
            tt2 tt2Var = (tt2) ii9Var.get(i);
            long v = tt2Var.a.v();
            yu5 yu5Var = tt2Var.b;
            if ((yu5Var.contains(1) || yu5Var.contains(2) || yu5Var.contains(4)) && v != Long.MIN_VALUE) {
                j = Math.min(j, v);
            }
            if (v != Long.MIN_VALUE) {
                j2 = Math.min(j2, v);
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

    @Override // iha
    public final void w(long j) {
        int i = 0;
        while (true) {
            ii9 ii9Var = this.a;
            if (i >= ii9Var.d) {
                return;
            }
            ((tt2) ii9Var.get(i)).w(j);
            i++;
        }
    }
}
