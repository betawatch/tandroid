// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class it2 implements aga {
    public final dh9 a;
    public long b;

    public it2(List list, List list2) {
        yt5 p = bu5.p();
        g5f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new ht2((aga) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // aga
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            dh9 dh9Var = this.a;
            if (i >= dh9Var.d) {
                break;
            }
            long e = ((ht2) dh9Var.get(i)).a.e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // aga
    public final boolean g() {
        int i = 0;
        while (true) {
            dh9 dh9Var = this.a;
            if (i >= dh9Var.d) {
                return false;
            }
            if (((ht2) dh9Var.get(i)).a.g()) {
                return true;
            }
            i++;
        }
    }

    @Override // aga
    public final boolean s(rg6 rg6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long e = e();
            if (e == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                dh9 dh9Var = this.a;
                if (i >= dh9Var.d) {
                    break;
                }
                long e2 = ((ht2) dh9Var.get(i)).a.e();
                boolean z3 = e2 != Long.MIN_VALUE && e2 <= rg6Var.a;
                if (e2 == e || z3) {
                    z |= ((ht2) dh9Var.get(i)).a.s(rg6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // aga
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            dh9 dh9Var = this.a;
            if (i >= dh9Var.d) {
                break;
            }
            ht2 ht2Var = (ht2) dh9Var.get(i);
            long t = ht2Var.a.t();
            bu5 bu5Var = ht2Var.b;
            if ((bu5Var.contains(1) || bu5Var.contains(2) || bu5Var.contains(4)) && t != Long.MIN_VALUE) {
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

    @Override // aga
    public final void u(long j) {
        int i = 0;
        while (true) {
            dh9 dh9Var = this.a;
            if (i >= dh9Var.d) {
                return;
            }
            ((ht2) dh9Var.get(i)).u(j);
            i++;
        }
    }
}
