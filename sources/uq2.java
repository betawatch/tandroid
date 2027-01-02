// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uq2 implements o7a {
    public final da9 a;
    public long b;

    public uq2(List list, List list2) {
        vp5 p = xp5.p();
        d7i.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new tq2((o7a) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override // o7a
    public final boolean d() {
        int i = 0;
        while (true) {
            da9 da9Var = this.a;
            if (i >= da9Var.d) {
                return false;
            }
            if (((tq2) da9Var.get(i)).a.d()) {
                return true;
            }
            i++;
        }
    }

    @Override // o7a
    public final long h() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            da9 da9Var = this.a;
            if (i >= da9Var.d) {
                break;
            }
            long h = ((tq2) da9Var.get(i)).a.h();
            if (h != Long.MIN_VALUE) {
                j = Math.min(j, h);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // o7a
    public final boolean s(gc6 gc6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long h = h();
            if (h == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                da9 da9Var = this.a;
                if (i >= da9Var.d) {
                    break;
                }
                long h2 = ((tq2) da9Var.get(i)).a.h();
                boolean z3 = h2 != Long.MIN_VALUE && h2 <= gc6Var.a;
                if (h2 == h || z3) {
                    z |= ((tq2) da9Var.get(i)).a.s(gc6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // o7a
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            da9 da9Var = this.a;
            if (i >= da9Var.d) {
                break;
            }
            tq2 tq2Var = (tq2) da9Var.get(i);
            long t = tq2Var.a.t();
            xp5 xp5Var = tq2Var.b;
            if ((xp5Var.contains(1) || xp5Var.contains(2) || xp5Var.contains(4)) && t != Long.MIN_VALUE) {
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

    @Override // o7a
    public final void u(long j) {
        int i = 0;
        while (true) {
            da9 da9Var = this.a;
            if (i >= da9Var.d) {
                return;
            }
            ((tq2) da9Var.get(i)).u(j);
            i++;
        }
    }
}
