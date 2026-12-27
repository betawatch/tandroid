// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uv2 implements rqa {
    public final tq9 a;
    public long b;

    public uv2(List list, List list2) {
        r06 p = t06.p();
        i4h.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new tv2((rqa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override // rqa
    public final boolean f() {
        int i = 0;
        while (true) {
            tq9 tq9Var = this.a;
            if (i >= tq9Var.d) {
                return false;
            }
            if (((tv2) tq9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // rqa
    public final long h() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            tq9 tq9Var = this.a;
            if (i >= tq9Var.d) {
                break;
            }
            long h = ((tv2) tq9Var.get(i)).a.h();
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

    @Override // rqa
    public final boolean s(yn6 yn6Var) {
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
                tq9 tq9Var = this.a;
                if (i >= tq9Var.d) {
                    break;
                }
                long h2 = ((tv2) tq9Var.get(i)).a.h();
                boolean z3 = h2 != Long.MIN_VALUE && h2 <= yn6Var.a;
                if (h2 == h || z3) {
                    z |= ((tv2) tq9Var.get(i)).a.s(yn6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // rqa
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            tq9 tq9Var = this.a;
            if (i >= tq9Var.d) {
                break;
            }
            tv2 tv2Var = (tv2) tq9Var.get(i);
            long t = tv2Var.a.t();
            t06 t06Var = tv2Var.b;
            if ((t06Var.contains(1) || t06Var.contains(2) || t06Var.contains(4)) && t != Long.MIN_VALUE) {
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

    @Override // rqa
    public final void v(long j) {
        int i = 0;
        while (true) {
            tq9 tq9Var = this.a;
            if (i >= tq9Var.d) {
                return;
            }
            ((tv2) tq9Var.get(i)).v(j);
            i++;
        }
    }
}
